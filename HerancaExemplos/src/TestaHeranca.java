public class TestaHeranca {
    public static void main(String[]args){
        AnimalHeranca animal = new AnimalHeranca("Bicho");
        CachorroHeranca cachorro = new CachorroHeranca("neneco");
        GatoHeranca gato = new GatoHeranca("Tico");

        animal.emitirSom();
        cachorro.emitirSom();
        gato.emitirSom();
    }
}
