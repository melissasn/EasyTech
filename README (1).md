# Biblioteca Digital

Projeto A3 – Algoritmos e Programação (Java) – 2026.2

## Objetivo do projeto

Sistema de **console** em Java para gerenciar uma biblioteca digital: cadastro e consulta de livros e categorias, controle de usuários e lista de livros favoritos de cada leitor.

## Problema que o sistema resolve

Organizar o acervo de uma biblioteca em um só lugar, de forma que:

- o **acervo** (livros e categorias) seja mantido apenas por quem tem responsabilidade sobre ele;
- os **leitores** consigam pesquisar livros e guardar seus favoritos;
- o **acesso** seja controlado: cada pessoa só enxerga e executa o que o seu perfil permite.

## Integrantes da equipe

| Nome | RA |
|------|------------------|
| _Melissa da Silva Nascimento_ | _12826216407_ |
| _Arthur Dias Almeida de Andrade_ | _12825132841_ |
| _Davi Peres Brito_ | _12826215832_ |
| _Hillo Guilherme do Nascimento Silva_ | _12821264810_ |

## Principais funcionalidades

- Login com e-mail e senha (3 tentativas) e cadastro de novos leitores.
- Cadastro, listagem, pesquisa (por título ou autor), alteração e exclusão de **livros**.
- Cadastro, listagem, alteração e exclusão de **categorias**.
- Cadastro, listagem, alteração, ativação/desativação e exclusão de **usuários**.
- **Favoritos**: o leitor adiciona, lista e remove livros favoritos.
- Relatório geral (quantidade de usuários por perfil, livros e categorias).
- Menu diferente para cada perfil de acesso.

### Regras de negócio

- O ISBN de um livro não pode se repetir.
- O ano de publicação deve estar entre 1000 e 2026.
- Não é possível cadastrar livro sem categoria existente.
- Não é possível excluir uma categoria que ainda tenha livros.
- O nome de uma categoria não pode se repetir.
- O e-mail de um usuário não pode se repetir e precisa ter formato válido.
- A senha precisa ter no mínimo 6 caracteres.
- Usuário desativado não consegue fazer login.
- O administrador não pode excluir nem desativar a si mesmo, nem o último administrador ativo.
- Quem se cadastra sozinho sempre vira **Leitor**.
- O mesmo livro não pode ser favoritado duas vezes; ao excluir um livro, ele sai dos favoritos de todos.

## Perfis de acesso e permissões

| Funcionalidade | Administrador | Bibliotecário | Leitor |
|---|:---:|:---:|:---:|
| Listar / pesquisar livros | Sim | Sim | Sim |
| Ver detalhes e listar por categoria | Não* | Não* | Sim |
| Cadastrar / alterar / excluir livros | Sim | Sim | Não |
| Cadastrar / alterar / excluir categorias | Sim | Sim | Não |
| Gerenciar usuários (CRUD, ativar/desativar) | Sim | Não | Não |
| Relatório geral | Sim | Não | Não |
| Favoritos e alterar a própria senha | Não | Não | Sim |

\* Essas opções existem só no menu do Leitor (o menu de gestão já mostra os dados completos).

O controle é feito de duas formas: (1) cada perfil abre **um menu diferente**; (2) as classes de operações conferem a permissão do usuário logado (`podeGerenciarUsuarios()` e `podeGerenciarAcervo()`) e respondem "Acesso negado" se o perfil não puder.

## Tecnologias utilizadas

- Java 17 (Java puro, sem frameworks e sem bibliotecas externas)
- Programação Orientada a Objetos
- `ArrayList` para guardar os dados em memória
- Interface de console com `Scanner`

> Os dados ficam apenas na memória: ao fechar o programa, tudo volta ao estado inicial.

## Requisitos para execução

- JDK 17 ou superior instalado (comando `javac -version` deve funcionar).
- Terminal (Prompt de Comando, PowerShell, Terminal do Linux ou similar).

## Passo a passo para compilar e executar

### Opção 1 – Windows

Dê dois cliques em `rodar.bat` ou, no Prompt de Comando, dentro da pasta do projeto:

```
rodar.bat
```

No PowerShell, use `.\rodar.bat`. Os arquivos compilados vão para a pasta `saida/`.

### Opção 2 – Linux

No terminal, dentro da pasta do projeto, dê permissão de execução ao script (só é preciso fazer isso uma vez):

```bash
chmod +x run.sh
```

Depois, para compilar e executar:

```bash
./run.sh
```

O script compila o código para a pasta `saida/` e inicia o sistema. Se a compilação falhar, o programa não é executado.

### Opção 3 – Manualmente (qualquer sistema)

Na pasta do projeto, compile:

```
javac -encoding UTF-8 -d saida src/biblioteca/*.java
```

Depois, execute:

```
java -cp saida biblioteca.Main
```

## Contas para demonstrar os perfis

| Perfil | E-mail | Senha |
|---|---|---|
| Administrador | admin@biblioteca.com | admin123 |
| Bibliotecário | biblio@biblioteca.com | biblio123 |
| Leitor | leitor@biblioteca.com | leitor123 |

### Roteiro sugerido de demonstração

1. Entrar como **Leitor**: pesquisar um livro, favoritar, ver favoritos. Tentar achar uma opção de cadastro de livro (não existe).
2. Entrar como **Bibliotecário**: cadastrar um livro e uma categoria; tentar excluir uma categoria com livros (bloqueado). Não há opção de usuários.
3. Entrar como **Administrador**: cadastrar um usuário, desativá-lo, tentar logar com ele (bloqueado), tentar excluir a si mesmo (bloqueado), ver o relatório.

## Estrutura geral das classes (pasta `src/biblioteca`)

| Classe | Papel |
|---|---|
| `Main` | Ponto de partida; só cria o `Sistema`. |
| `Sistema` | Menu inicial, login, cadastro de leitor e escolha do menu pelo perfil. |
| `Usuario` (abstrata) | Dados comuns e permissões padrão (todas negadas). |
| `Administrador`, `Bibliotecario`, `Leitor` | Herdam de `Usuario` e sobrescrevem as permissões. O `Leitor` guarda a lista de favoritos. |
| `Livro`, `Categoria` | Entidades do acervo. |
| `Biblioteca` | Guarda as listas (usuários, livros, categorias), faz buscas e contagens e carrega os dados iniciais. |
| `MenuAdministrador`, `MenuBibliotecario`, `MenuLeitor` | Menus de cada perfil (`do-while` + `switch`). |
| `OperacoesLivros`, `OperacoesCategorias`, `OperacoesUsuarios` | Cadastro, alteração, exclusão e consultas, com conferência de permissão. |
| `Entrada` | Leitura e validação do que é digitado (números, e-mail, senha, S/N). |

