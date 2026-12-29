public class Livro {
    private String titulo;
    private String autor;
    private int totalPaginas;
    private int paginaAtual;

    private Status status;



    public Livro(String titulo, String autor, int totalPaginas)
    {
        this.titulo = titulo;
        this.autor = autor;
        this.totalPaginas = totalPaginas;
        this.paginaAtual = 0;
        this.status = Status.QUERO_LER;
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

    public Status getStatus(){
        return status;
    }

    //atualiza andamento da leitura
    public void atualizarPagina(int pagina){
        if (pagina < 0 || pagina > totalPaginas){
            throw new IllegalArgumentException("Página inválida. A página deve estar entre 0 e " + totalPaginas + ".");
        } else {
            this.paginaAtual = pagina;
        }

        //atualizando status da leitura
        if (paginaAtual == 0) {
            status = Status.QUERO_LER;
        } else if (paginaAtual == totalPaginas) {
            status = Status.LIDO;
        } else {
            status = Status.LENDO;
        }
    }

    //classificando livro como abandonado
    public void abandonar(){
        if(status != Status.LENDO){
            throw new IllegalStateException("Apenas livros classificados como 'LENDO' podem ser abandonados!");
        } else{
            status = Status.ABANDONADO;
        }
    }


    //calculando porcentagem de leitura
    public double calcularProgresso(){
        double porcentagem = (double)(paginaAtual * 100) / totalPaginas;
        return porcentagem; 
    }

    @Override
    public String toString(){
        return String.format("%s - Autor: %s - Total de Páginas: %d - Página Atual: %d" +
        " - Progresso: %.2f%% - Status: %s", titulo, autor, totalPaginas, paginaAtual, calcularProgresso(), status.getDescricao());
    }



    

    






    
}
