package br.com.etecfer.enciclopediacopa.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.etecfer.enciclopediacopa.model.Jogador;
import br.com.etecfer.enciclopediacopa.repository.AvaliacaoRepository;
import br.com.etecfer.enciclopediacopa.repository.FavoritoRepository;
import br.com.etecfer.enciclopediacopa.repository.JogadorRepository;

@Service
public class JogadorService {

    @Autowired
    private JogadorRepository jogadorRepository;

    @Autowired
    private FavoritoRepository favoritoRepository;

    @Autowired
    private AvaliacaoRepository avaliacaoRepository;

    public List<Jogador> buscar(String termo) {
        if (termo == null || termo.isBlank()) {
            return jogadorRepository.findAllByOrderByNomeAsc();
        }
        String busca = termo.trim();
        return jogadorRepository.findByNomeContainingIgnoreCaseOrSelecaoContainingIgnoreCaseOrderByNomeAsc(
                busca, busca);
    }

    public Jogador buscarPorId(Long id) {
        Jogador jogador = jogadorRepository.findById(id).orElse(null);
        if (jogador == null) {
            throw new IllegalArgumentException("Jogador não encontrado.");
        }
        return jogador;
    }

    public Jogador salvar(Jogador jogador) {
        if (jogador.getClube() == null || jogador.getClube().isBlank()) {
            jogador.setClube("Não informado");
        }
        return jogadorRepository.save(jogador);
    }

    @Transactional
    public void excluir(Long id) {
        Jogador jogador = buscarPorId(id);
        avaliacaoRepository.deleteByJogadorId(id);
        favoritoRepository.deleteByJogadorId(id);
        jogadorRepository.delete(jogador);
    }

    public Map<Long, String> rotulosDeFavoritos(List<Jogador> jogadores) {
        Map<Long, String> rotulos = new HashMap<>();
        if (jogadores.isEmpty()) {
            return rotulos;
        }

        List<Long> ids = new ArrayList<>();
        for (Jogador jogador : jogadores) {
            ids.add(jogador.getId());
        }

        // Uma consulta conta os favoritos de todos os jogadores da página.
        List<Object[]> resultados = favoritoRepository.contarPorJogador(ids);
        for (Object[] resultado : resultados) {
            Long jogadorId = (Long) resultado[0];
            long quantidade = (Long) resultado[1];
            String texto = formatarQuantidade(quantidade);
            if (quantidade == 1) {
                texto += " favorito";
            } else {
                texto += " favoritos";
            }
            rotulos.put(jogadorId, texto);
        }
        return rotulos;
    }

    private String formatarQuantidade(long quantidade) {
        if (quantidade < 1000) {
            return String.valueOf(quantidade);
        }
        if (quantidade == 1000000) {
            return "1 milhão";
        }
        if (quantidade >= 1000000) {
            return String.format(Locale.forLanguageTag("pt-BR"), "%.1f", quantidade / 1000000.0)
                    .replace(",0", "") + " milhões";
        }
        return String.format(Locale.forLanguageTag("pt-BR"), "%.1f", quantidade / 1000.0)
                .replace(",0", "") + " mil";
    }
}
