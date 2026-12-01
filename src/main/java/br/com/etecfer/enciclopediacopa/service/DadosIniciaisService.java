package br.com.etecfer.enciclopediacopa.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import br.com.etecfer.enciclopediacopa.model.Jogador;
import br.com.etecfer.enciclopediacopa.model.Perfil;
import br.com.etecfer.enciclopediacopa.model.Usuario;
import br.com.etecfer.enciclopediacopa.repository.JogadorRepository;
import br.com.etecfer.enciclopediacopa.repository.UsuarioRepository;

@Component
public class DadosIniciaisService implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private JogadorRepository jogadorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${app.admin.email}")
    private String emailAdmin;

    @Value("${app.admin.password}")
    private String senhaAdmin;

    @Override
    public void run(String... args) {
        if (!usuarioRepository.existsByEmailIgnoreCase(emailAdmin)) {
            Usuario admin = new Usuario("Administrador", emailAdmin.toLowerCase(),
                    passwordEncoder.encode(senhaAdmin), Perfil.ADMIN);
            usuarioRepository.save(admin);
        }

        // Os exemplos são inseridos somente quando o banco está sem jogadores.
        if (jogadorRepository.count() == 0) {
            cadastrarJogador("Lionel Messi", "Argentina", "Atacante", 10,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/7/74/Lionel_Messi_close-up.jpg/500px-Lionel_Messi_close-up.jpg");
            cadastrarJogador("Cristiano Ronaldo", "Portugal", "Atacante", 7,
                    "https://upload.wikimedia.org/wikipedia/commons/6/64/Cristiano_Ronaldo_2018_%28cropped%29.jpg");
            cadastrarJogador("Kylian Mbappe", "Franca", "Atacante", 10,
                    "https://upload.wikimedia.org/wikipedia/commons/thumb/4/45/Kylian_Mbapp%C3%A9.jpg/500px-Kylian_Mbapp%C3%A9.jpg");
            cadastrarJogador("Neymar Jr.", "Brasil", "Atacante", 10,
                    "https://upload.wikimedia.org/wikipedia/commons/a/aa/Neymar_ney_%28cropped%29.jpg");
            cadastrarJogador("Vinicius Junior", "Brasil", "Atacante", 7,
                    "https://upload.wikimedia.org/wikipedia/commons/f/f7/Vinicius_Junior_%282025%29.jpg");
            cadastrarJogador("Luka Modric", "Croacia", "Meio-campista", 10,
                    "https://upload.wikimedia.org/wikipedia/commons/1/12/Luka_Modric_Croatia_v_Portugal_2_July_2026-025.jpg");
            cadastrarJogador("Harry Kane", "Inglaterra", "Atacante", 9,
                    "https://upload.wikimedia.org/wikipedia/commons/9/9c/Harry_Kane.jpg");
            cadastrarJogador("Kevin De Bruyne", "Belgica", "Meio-campista", 7,
                    "https://upload.wikimedia.org/wikipedia/commons/3/36/Kevin_De_Bruyne.jpg");
            cadastrarJogador("Son Heung-min", "Coreia do Sul", "Atacante", 7,
                    "https://upload.wikimedia.org/wikipedia/commons/f/f4/Son_Heung-min_2016.jpg");
            cadastrarJogador("Mohamed Salah", "Egito", "Atacante", 11,
                    "https://upload.wikimedia.org/wikipedia/commons/0/03/Mohamed_Salah.JPG");
        }
    }

    private void cadastrarJogador(String nome, String selecao, String posicao,
                                  Integer camisa, String foto) {
        Jogador jogador = new Jogador(nome, selecao, posicao, camisa, "Não informado", null);
        jogador.setImagemUrl(foto);
        jogadorRepository.save(jogador);
    }
}
