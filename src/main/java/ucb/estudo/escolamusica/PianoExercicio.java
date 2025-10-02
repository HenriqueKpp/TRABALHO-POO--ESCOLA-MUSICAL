package ucb.estudo.escolamusica;

public class PianoExercicio extends InstrumentoMusical{

    private int numeroTeclas;

    public PianoExercicio(String nome, String material, int teclas) {
        super(nome, material);
        this.numeroTeclas = teclas;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando uma bela melodia no "+nome+" usando "+ numeroTeclas + " teclas.");
        System.out.println("Executando uma sonata classica");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a tensao das cordas internas do piano");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Numero de teclas :" + numeroTeclas);
    }
}
