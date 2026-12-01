package br.com.etecfer.enciclopediacopa.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import br.com.etecfer.enciclopediacopa.model.Avaliacao;
import br.com.etecfer.enciclopediacopa.model.Jogador;
import br.com.etecfer.enciclopediacopa.model.Usuario;
import br.com.etecfer.enciclopediacopa.repository.AvaliacaoRepository;
import br.com.etecfer.enciclopediacopa.repository.FavoritoRepository;
import br.com.etecfer.enciclopediacopa.service.JogadorService;

@Controller
public class JogadorController {

    @Autowired
    private JogadorService jogadorService;

    @Autowired
    private FavoritoRepository favoritoRepository;

    @Autowired
    private AvaliacaoRepository avaliacaoRepository;

    @GetMapping("/jogadores/{id}")
    public String detalhes(@PathVariable Long id,
                           @AuthenticationPrincipal(errorOnInvalidType = false) Usuario usuario,
                           Model model) {
        Jogador jogador = jogadorService.buscarPorId(id);
        List<Jogador> jogadores = new ArrayList<>();
        jogadores.add(jogador);
        model.addAttribute("jogador", jogador);
        model.addAttribute("rotulosFavoritos", jogadorService.rotulosDeFavoritos(jogadores));

        List<Avaliacao> avaliacoes = avaliacaoRepository.listarComUsuario(id);
        int soma = 0;
        Integer minhaNota = null;
        for (Avaliacao avaliacao : avaliacoes) {
            soma += avaliacao.getNota();
            if (usuario != null && avaliacao.getUsuario().getId().equals(usuario.getId())) {
                minhaNota = avaliacao.getNota();
            }
        }
        double media = 0;
        if (!avaliacoes.isEmpty()) {
            media = (double) soma / avaliacoes.size();
        }

        boolean favoritado = false;
        if (usuario != null) {
            favoritado = favoritoRepository.existsByUsuarioIdAndJogadorId(usuario.getId(), id);
        }

        model.addAttribute("avaliacoes", avaliacoes);
        model.addAttribute("media", media);
        model.addAttribute("favoritado", favoritado);
        model.addAttribute("minhaNota", minhaNota);
        return "jogadores/detalhe";
    }
}
