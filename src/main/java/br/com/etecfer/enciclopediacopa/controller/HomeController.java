package br.com.etecfer.enciclopediacopa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.com.etecfer.enciclopediacopa.model.Jogador;
import br.com.etecfer.enciclopediacopa.service.JogadorService;

@Controller
public class HomeController {

    @Autowired
    private JogadorService jogadorService;

    @GetMapping({"/", "/jogadores"})
    public String inicio(@RequestParam(required = false) String busca,
                         @RequestParam(required = false) String saiu,
                         Model model) {
        List<Jogador> jogadores = jogadorService.buscar(busca);
        model.addAttribute("jogadores", jogadores);
        model.addAttribute("rotulosFavoritos", jogadorService.rotulosDeFavoritos(jogadores));
        model.addAttribute("busca", busca);
        if (saiu != null) {
            model.addAttribute("mensagem", "Você saiu da sua conta.");
        }
        return "index";
    }

    @GetMapping("/acesso-negado")
    public String acessoNegado() {
        return "acesso-negado";
    }
}
