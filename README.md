# Enciclopédia da Copa

Projeto escolar em Java 17, Spring Boot, Thymeleaf, Bootstrap 5 e PostgreSQL.

A página inicial mostra os jogadores. A seleção é uma informação do jogador, como nome e posição. O usuário pode pesquisar, abrir um perfil, favoritar e dar uma nota de 1 a 5 estrelas. O administrador pode cadastrar, editar e excluir jogadores, informando a URL da foto.

## Como executar

1. Crie o banco `Enciclopedia_db` no PostgreSQL.
2. Confira endereço, usuário e senha em `src/main/resources/application.properties`.
3. Abra a pasta do projeto na IDE e execute `EnciclopediaCopaApplication.java`, ou use o terminal.

```bash
mvn spring-boot:run
```

Acesse http://localhost:8080. A conta administrativa inicial usa o e-mail e a senha definidos em `app.admin.email` e `app.admin.password`.

## Onde está cada parte

| Pasta ou arquivo | O que faz |
|---|---|
| `model` | Classes Jogador, Usuario, Favorito e Avaliacao |
| `repository` | Acesso ao banco |
| `service` | Regras de pesquisa, cadastro e interações |
| `controller` | Recebe os formulários e escolhe a página |
| `templates` | Páginas HTML completas, cada uma com seu menu e formulário |
| `static/css/estilo.css` | Vidro discreto do menu e botões, e tamanhos das fotos |
| `DadosIniciaisService` | Cria o administrador e os dez jogadores de exemplo |

Os controllers e services usam `@Autowired`, como nos projetos de exemplo da turma. As listas são percorridas com `for`. Os formulários usam `th:object` e `th:field`.

Login, permissões e criptografia de senha ficam em `SecurityConfig` e `UsuarioService`.

## Dados e fotos

Os dez exemplos são criados somente quando a tabela de jogadores está vazia. A versão simplificada preserva os jogadores, favoritos e avaliações já existentes. A seleção fica no campo `selecao` do jogador.

Fotos são informadas por URL, como `https://exemplo.com/foto.jpg`. No formulário de edição, deixar a URL vazia mantém a foto atual. Marcar “Remover a foto atual” limpa a foto. Fotos locais de versões anteriores continuam acessíveis pela pasta `uploads`. As fotos iniciais vêm do Wikimedia Commons. Se a foto falhar, a página mostra uma imagem padrão. O Bootstrap é carregado por CDN.

A consulta de favoritos conta usuários distintos e reúne os totais dos jogadores da página em uma única consulta. Isso evita consultar o banco separadamente para cada card. Cada conta possui uma avaliação por jogador e pode atualizar a própria nota.

As entidades continuam usando as mesmas tabelas e sequências do PostgreSQL. A configuração `ddl-auto=update` é mantida.

A lista de favoritos é buscada diretamente pelo repositório. A service de interações reutiliza a busca de jogadores da `JogadorService`.
