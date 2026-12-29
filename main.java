import java.util.List;

public static void main(String[] args) {
    Livro livro1 = new Livro("O Senhor dos Anéis: A Sociedade do Anel", "J. R. R. Tolkien",
            608);
    Livro livro2 = new Livro("O Senhor dos Anéis: As Duas Torres", "J. R. R. Tolkien",
            464);

    
    
    // atualizando página atual
    livro1.atualizarPagina(25);
    livro2.atualizarPagina(60);

    // abandonando livro
    livro1.abandonar();
    
    //adicionando livros na estante
    Estante estante = new Estante();
    estante.adicionarLivro(livro1);
    estante.adicionarLivro(livro2);


    //imprimindo estante
    //System.out.println(estante.livros);

    //filtrando livros por status de leitura
    System.out.println(estante.listarPorStatus(Status.LENDO));

    //calculando total de páginas lidas
    System.out.println(estante.totalPaginasLidas());

    // imprimindo os livros
    //System.out.println(livro1);
    //System.out.println(livro2);

}