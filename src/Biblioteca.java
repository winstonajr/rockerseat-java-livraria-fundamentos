import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();


    public List<Autor> getAutores() {
        return autores;
    }
    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }
    public List<Livro> getLivros() {
        return livros;
    }

    public void cadastrarLivros(Livro livro){
        livros.add(livro);

    }
    public void listarLivros(){
        boolean livrosEncontrados = false;

        for (Livro livro : livros){
            if (livro.isDisponivel()){
                System.out.printf("Id: %d \n", livro.getId());
                System.out.printf("Titulo: %s \n", livro.getTitulo());
                System.out.printf("Autor: %s \n\n", livro.getAutor().getNome());

                livrosEncontrados = true;
            }
        }
        if (!livrosEncontrados){
            System.out.println("Não há livros disponíveis");
        }

    }
    public void realizarEmprestimo(int livroId, String nomeCliente){
        Livro livroEncontrado = null;
        for (Livro livro : livros){
            if (livro.getId() == livroId && livro.isDisponivel()){
                System.out.printf("Livro: %s disponível \n",livro.getTitulo());
                livroEncontrado = livro;
                break;
            }
        }
        if (livroEncontrado == null){
            System.out.print("Não há livros disponíveis com esse id");
            return;
        }
        livroEncontrado.setDisponivel(false);
        livroEncontrado.setDataAtualizacao(LocalDate.now());

        Emprestimo emprestimo = new Emprestimo(livroEncontrado, nomeCliente, LocalDate.now());
        emprestimos.add(emprestimo);
        System.out.println("Livro emprestado com sucesso!");
    }
}
