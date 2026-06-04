public class Peca {
    protected String tipo;

    public Peca(String tipo) {
        this.tipo = tipo;
    }

    public void mover() {
        System.out.println("A peça " + tipo + " realizou um movimento.");
    }
}