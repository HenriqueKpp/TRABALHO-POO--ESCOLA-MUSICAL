package ucb.estudo.escolamusica;

public class BateriaExercicio extends InstrumentoMusical {

    private int numeroPecas;

    public BateriaExercicio(String nome, String material, int pecas) {
        super(nome, material);
        this.numeroPecas = pecas;
    }

    @Override
    public void tocar() {
        System.out.println("Marcando o ritmo na "+ nome + "com " + numeroPecas + "numero de peças");
        System.out.println("Boom! Tss!");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a tensao das peles dos tambores");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Numero de peças : " +numeroPecas);
    }
}

