public class Livro {
    private String titulo;
    private String autor;
    private int totalPaginas;
    private int paginaAtual;


    public Livro(String titulo, String autor, int totalPaginas)
    {
        this.titulo = titulo;
        this.autor = autor;
        this.totalPaginas = totalPaginas;
        this.paginaAtual = 0;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getAutor(){
        return autor;
    }

    public void setAutor(String autor){
        this.autor = autor;
    }

    public int getTotalPaginas(){
        return totalPaginas;
    }

    public int getPaginaAtual(){
        return paginaAtual;
    }
             

    @Override
    public String toString(){
        return titulo + " - Autor: " + autor + " - Total de Páginas: " + totalPaginas + " - Página Atual: " + paginaAtual;
    }



    

    






    
}
