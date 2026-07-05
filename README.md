# Projeto: Sistema de Livraria de Livros

Este projeto é uma ótima oportunidade para aplicar e expandir seus conhecimentos em **Java**, colocando em prática os conceitos de **classes**, **objetos**, **listas** e **interação com o usuário**.

## Objetivo

Desenvolver um sistema de console para gerenciar o empréstimo de livros de uma biblioteca.

O programa deverá interagir com o usuário, permitindo que ele:

- Visualize os livros disponíveis;
- Realize o empréstimo de um livro.

---

# Funcionamento do Sistema

## 1. Início

O programa iniciará em um loop perguntando ao usuário se ele deseja visualizar a lista de livros disponíveis.

## 2. Listagem

Caso a resposta seja **"SIM"**, o sistema deverá exibir no console todos os livros que ainda **não foram emprestados**.

## 3. Empréstimo

Após visualizar a lista, o usuário poderá:

1. Escolher um livro pelo seu **ID**;
2. Informar seu nome;
3. Registrar o empréstimo.

Após isso, o sistema deverá:

- Confirmar o empréstimo com uma mensagem de sucesso;
- Marcar o livro como **indisponível**.

## 4. Encerramento

O sistema deverá finalizar quando:

- O usuário responder **"NÃO"** na pergunta inicial; ou
- Após a conclusão de um empréstimo.

Antes de encerrar, exiba uma mensagem de despedida.

---

# Estrutura do Projeto

O projeto será dividido em algumas classes para manter a organização.

## Classe `Livro`

| Atributo | Descrição |
|----------|-----------|
| `id` | Identificador único do livro |
| `titulo` | Título do livro |
| `autor` | Autor do livro (`Autor`) |
| `disponivel` | Indica se o livro está disponível |
| `dataCadastro` | Data de cadastro |
| `dataAtualizacao` | Data da última atualização |

---

## Classe `Autor`

| Atributo | Descrição |
|----------|-----------|
| `id` | Identificador único do autor |
| `nome` | Nome do autor |
| `dataNascimento` | Data de nascimento |

---

## Classe `Emprestimo`

| Atributo | Descrição |
|----------|-----------|
| `id` | Identificador único do empréstimo |
| `livro` | Livro emprestado (`Livro`) |
| `nomeCliente` | Nome do cliente |
| `dataEmprestimo` | Data do empréstimo |
| `dataDevolucao` | Data da devolução (pode ser `null`) |

---

## Classe `Biblioteca`

| Atributo | Descrição |
|----------|-----------|
| `livros` | Lista de livros |
| `autores` | Lista de autores |
| `emprestimos` | Lista de empréstimos |

---

# Dica

Uma possível estrutura para a classe `Biblioteca`:

```java
private List<Livro> livros = new ArrayList<>();
private List<Autor> autores = new ArrayList<>();
private List<Emprestimo> emprestimos = new ArrayList<>();
```

---

# Indo Além: Evoluindo o Projeto

Caso queira tornar o projeto mais completo, considere implementar as funcionalidades abaixo.

## Desenvolva um Menu Interativo

Substitua a pergunta inicial por um menu completo contendo várias opções.

Exemplo:

```text
1 - Listar livros disponíveis
2 - Realizar empréstimo
3 - Cadastrar livro
4 - Sair
```

Uma funcionalidade interessante seria permitir o cadastro de novos livros em tempo real.

Nesse fluxo, o sistema deverá solicitar ao usuário:

- ID
- Título
- Autor
- Demais informações necessárias

Após o cadastro, o livro deverá ficar imediatamente disponível para empréstimo.

---

## Aprimore o Gerenciamento de Usuários e Empréstimos

Crie uma nova classe chamada `Cliente`.

### Classe `Cliente`

| Atributo | Descrição |
|----------|-----------|
| `id` | Identificador do cliente |
| `nome` | Nome do cliente |
| `email` | Email do cliente |

Depois implemente funcionalidades como:

- Cadastro de clientes;
- Listagem de clientes cadastrados;
- Associação do empréstimo a um cliente;
- Consulta do histórico de empréstimos de um cliente.

---

## Implemente Buscas e Filtros

Em vez de apenas listar todos os livros, permita que o usuário faça pesquisas.

Exemplos de funcionalidades:

- Buscar livros pelo título;
- Buscar livros pelo autor;
- Filtrar livros por gênero;
- Filtrar livros pela data de cadastro;
- Exibir apenas livros disponíveis para empréstimo.

---

# Resumo das Funcionalidades

## Obrigatórias

- Listar livros disponíveis;
- Realizar empréstimos;
- Marcar livros como indisponíveis;
- Encerrar o programa após o empréstimo ou quando o usuário desejar sair.

## Extras

- Menu interativo;
- Cadastro de livros;
- Cadastro de clientes;
- Histórico de empréstimos;
- Busca por título;
- Busca por autor;
- Filtros de pesquisa.