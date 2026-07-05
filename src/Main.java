void main() {
    Biblioteca biblioteca = new Biblioteca();
    Scanner scanner = new Scanner(System.in);

    Autor autor1 = new Autor("J.R.R. Tolkien", LocalDate.of(1892, 1, 3));
    Autor autor2 = new Autor("Machado de Assis", LocalDate.of(1839, 6, 21));

    biblioteca.cadastrarLivros(new Livro("O Senhor dos Anéis", autor1, true, LocalDate.now()));
    biblioteca.cadastrarLivros(new Livro("Dom Casmurro", autor2, true, LocalDate.now()));
    biblioteca.cadastrarLivros(new Livro("Memórias Póstumas de Brás Cubas", autor2, true, LocalDate.now()));

    System.out.println("Bem-Vindo ao Sistema de livraria");

    while (true){
        System.out.println("Deseja visualizar a lista de livros disponíveis?(N/s)");
        String resposta = scanner.nextLine().trim().toUpperCase();
        if (resposta.equals("N")){
            break;
        }
        if (resposta.equals("S")){
            biblioteca.listarLivros();

            System.out.println("Digite o id do livro que deseja pegar emprestado(0 para sair)");
            int livroId = scanner.nextInt();
            scanner.nextLine();

            if (livroId == 0){
                break;
            }

            System.out.print("Informe o seu nome: ");
            String nomeCliente = scanner.nextLine();

            biblioteca.realizarEmprestimo(livroId, nomeCliente);
            break;
        }else {
            System.out.println("Opção invalida!");
        }

    }
    System.out.println("\nObrigado por usar a nossa Livraria! Até mais.");
}
