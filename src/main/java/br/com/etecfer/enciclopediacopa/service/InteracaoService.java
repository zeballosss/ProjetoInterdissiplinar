package br.com.etecfer.enciclopediacopa.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.etecfer.enciclopediacopa.model.Avaliacao;
import br.com.etecfer.enciclopediacopa.model.Favorito;
import br.com.etecfer.enciclopediacopa.model.Jogador;
import br.com.etecfer.enciclopediacopa.model.Usuario;
import br.com.etecfer.enciclopediacopa.repository.AvaliacaoRepository;
import br.com.etecfer.enciclopediacopa.repository.FavoritoRepository;
import br.com.etecfer.enciclopediacopa.repository.UsuarioRepository;

@Service
public class InteracaoService {

    @Autowired
    private FavoritoRepository favoritoRepository;
    @Autowired
    private AvaliacaoRepository avaliacaoRepository;
    @Autowired
    private JogadorService jogadorService;
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Transactional
    public boolean alternarFavorito(Long usuarioId, Long jogadorId) {
        Usuario usuario = buscarUsuario(usuarioId);
        Favorito favorito = favoritoRepository.findByUsuarioIdAndJogadorId(usuarioId, jogadorId).orElse(null);
        if (favorito != null) {
            favoritoRepository.delete(favorito);
            return false;
        }

        Jogador jogador = jogadorService.buscarPorId(jogadorId);
        favoritoRepository.save(new Favorito(usuario, jogador));
        return true;
    }

    @Transactional
    public void avaliar(Long usuarioId, Long jogadorId, Integer nota) {
        if (nota == null || nota < 1 || nota > 5) {
            throw new IllegalArgumentException("A nota deve estar entre 1 e 5.");
        }

        Usuario usuario = buscarUsuario(usuarioId);
        Jogador jogador = jogadorService.buscarPorId(jogadorId);
        Avaliacao avaliacao = avaliacaoRepository.findByUsuarioIdAndJogadorId(usuarioId, jogadorId).orElse(null);
        if (avaliacao == null) {
            avaliacao = new Avaliacao(usuario, jogador, nota);
        }

        avaliacao.setNota(nota);
        avaliacaoRepository.save(avaliacao);
    }

    private Usuario buscarUsuario(Long id) {
        Usuario usuario = usuarioRepository.buscarParaInteracao(id).orElse(null);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não encontrado.");
        }
        return usuario;
    }

}
