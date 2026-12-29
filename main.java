public static void main(String[] args) {
    Livro livro1 = new Livro("O Senhor dos Anéis: A Sociedade do Anel", "J. R. R. Tolkien",
     608);
    Livro livro2 = new Livro("O Senhor dos Anéis: As Duas Torres", "J. R. R. Tolkien",
     464);


//atualizando página atual
livro1.atualizarPagina(25);
livro2.atualizarPagina(60);

//abandonado livro
livro1.abandonar();

//calculando progresso do livro1
System.out.printf("Progresso do livro 1: %.2f%% ", livro1.calcularProgresso());


//imprimindo os livros
System.out.println(livro1);
System.out.println(livro2);
}