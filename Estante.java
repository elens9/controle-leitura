import java.util.ArrayList;
import java.util.List;

public class Estante {

    List<Livro> livros = new ArrayList<>();

    //adicionando livro na estante
    public void adicionarLivro(Livro livro){
        livros.add(livro);
    }

    //removendo livro da estante pelo título
    public boolean removerPorTitulo(String titulo){
        livros.removeIf(livro -> livro.getTitulo().equalsIgnoreCase(titulo));
        return true;
    }

    //listando livros por classificação de leitura
    public List<Livro> listarPorStatus(Status status){
        List<Livro> encontrados = new ArrayList<>();
        for (Livro livro : livros){
            if(livro.getStatus().equals(status)){
                encontrados.add(livro);
                
            }
        }
        return encontrados;
    }

    //calcular total de paginas lidas
    public int totalPaginasLidas(){
        int total = 0;

        for(Livro livro : livros){
            total += livro.getPaginaAtual();
        }

        return total;
    }

    
}
