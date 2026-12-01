package br.com.etecfer.enciclopediacopa.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.com.etecfer.enciclopediacopa.model.Jogador;
import br.com.etecfer.enciclopediacopa.service.JogadorService;
import jakarta.validation.Valid;

@Controller
public class AdminJogadorController {

    @Autowired
    private JogadorService jogadorService;

    @GetMapping("/admin/jogadores")
    public String listar(Model model) {
        model.addAttribute("jogadores", jogadorService.buscar(null));
        return "admin/jogadores/lista";
    }

    @GetMapping("/admin/jogadores/novo")
    public String novo(Model model) {
        model.addAttribute("jogador", new Jogador());
        model.addAttribute("titulo", "Cadastrar jogador");
        return "admin/jogadores/formulario";
    }

    @GetMapping("/admin/jogadores/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("jogador", jogadorService.buscarPorId(id));
        model.addAttribute("titulo", "Editar jogador");
        return "admin/jogadores/formulario";
    }

    @PostMapping("/admin/jogadores/salvar")
    public String salvar(@Valid @ModelAttribute("jogador") Jogador jogador,
                         BindingResult resultado,
                         @RequestParam(name = "novaImagemUrl", required = false) String novaImagemUrl,
                         @RequestParam(name = "removerImagem", defaultValue = "false") boolean removerImagem,
                         Model model,
                         RedirectAttributes atributos) {

        String titulo = "Cadastrar jogador";
        if (jogador.getId() != null) {
            titulo = "Editar jogador";
        }
        if (resultado.hasErrors()) {
            return exibirFormulario(model, titulo, novaImagemUrl, null);
        }

        String imagemAnterior = null;
        if (jogador.getId() != null) {
            imagemAnterior = jogadorService.buscarPorId(jogador.getId()).getImagemUrl();
        }
        jogador.setImagemUrl(imagemAnterior);

        if (removerImagem) {
            jogador.setImagemUrl(null);
        } else if (novaImagemUrl != null && !novaImagemUrl.isBlank()) {
            String url = novaImagemUrl.trim();
            if (!url.startsWith("https://") && !url.startsWith("http://")) {
                return exibirFormulario(model, titulo, novaImagemUrl,
                        "A URL da imagem deve começar com http:// ou https://.");
            }
            if (url.length() > 500) {
                return exibirFormulario(model, titulo, novaImagemUrl,
                        "A URL deve ter no máximo 500 caracteres.");
            }
            jogador.setImagemUrl(url);
        }

        jogadorService.salvar(jogador);
        atributos.addFlashAttribute("mensagem", "Jogador salvo com sucesso.");
        return "redirect:/admin/jogadores";
    }

    private String exibirFormulario(Model model, String titulo, String imagemUrl, String erro) {
        model.addAttribute("titulo", titulo);
        model.addAttribute("imagemUrlDigitada", imagemUrl);
        if (erro != null) {
            model.addAttribute("erroImagem", erro);
        }
        return "admin/jogadores/formulario";
    }

    @PostMapping("/admin/jogadores/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes atributos) {
        jogadorService.excluir(id);
        atributos.addFlashAttribute("mensagem", "Jogador excluído.");
        return "redirect:/admin/jogadores";
    }

}
