public enum Status {
    QUERO_LER("Quero Ler"),
    LENDO("Lendo"),
    LIDO("Lido"),
    ABANDONADO("Abandonado");

    private final String descricao;


    Status(String descricao){
        this.descricao = descricao;
    
    }

    public String getDescricao(){
        return descricao;
    }


}
