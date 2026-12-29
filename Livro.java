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

    //atualiza andamento da leitura
    public void atualizarPagina(int pagina){
        if (pagina < 0 || pagina > totalPaginas){
            throw new IllegalArgumentException("Página inválida. A página deve estar entre 0 e " + totalPaginas + ".");
        } else {
            this.paginaAtual = pagina;
        }
}       

    public double calcularProgresso(){
        double porcentagem = (double)(paginaAtual * 100) / totalPaginas;
        return porcentagem;
        
    }

    @Override
    public String toString(){
        return String.format("%s - Autor: %s - Total de Páginas: %d - Página Atual: %d" +
        "- Progresso: %.2f%%", titulo, autor, totalPaginas, paginaAtual, calcularProgresso());
    }



    

    






    
}
