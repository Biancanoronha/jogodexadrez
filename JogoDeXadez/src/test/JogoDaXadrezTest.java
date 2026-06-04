public class JogoDaXadrezTest {
    public static void main(String[] args) {
        Tabuleiro tabuleiro = new Tabuleiro();
        tabuleiro.exibir();
 
        Peca rei = new Rei();
        Peca rainha = new Rainha();
        Peca torre = new Torre();
        Peca bispo = new Bispo();
        Peca cavalo = new Cavalo();
        Peca peao = new Peao();
 
        rei.mover();
        rainha.mover();
        torre.mover();
        bispo.mover();
        cavalo.mover();
        peao.mover();
 
        System.out.println("Objetos instanciados com sucesso!");
    }
}
 