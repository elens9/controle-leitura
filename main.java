public static void main(String[] args) {
    Livro livro1 = new Livro("O Senhor dos Anéis: A Sociedade do Anel", "J. R. R. Tolkien",
     608);
    Livro livro2 = new Livro("O Senhor dos Anéis: As Duas Torres", "J. R. R. Tolkien",
     464);

//imprimindo os livros
System.out.println(livro1.toString());
System.out.println(livro2.toString());

//atualizando página atual do livro1
livro1.atualizarPagina(69);
System.out.println("Página atual do livro 1: " + livro1.getPaginaAtual());

//calculando progresso do livro1
System.out.printf("Progresso do livro 1: %.2f%% ", livro1.calcularProgresso());
}


