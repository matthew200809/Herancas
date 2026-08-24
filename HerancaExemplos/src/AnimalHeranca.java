public class AnimalHeranca {
    private String nome;
    public AnimalHeranca(String nome){
        this.nome = nome;
    }

    public void emitirSom(){
        System.out.println("Meus bebes.");
    }

    public String getNome(){
        return nome;
    }
}
