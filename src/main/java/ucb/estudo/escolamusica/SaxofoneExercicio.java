package ucb.estudo.escolamusica;

public class SaxofoneExercicio extends InstrumentoMusical {

    private  String tipo;

    public SaxofoneExercicio(String nome, String material, String tipo) {
        super(nome, material);
        this.tipo = tipo;
    }


    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();

    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a embocadura e as chaves do saxofone");
    }

    @Override
    public void tocar() {
        System.out.println("Tocand jazz suave no " + nome);
    }
}
