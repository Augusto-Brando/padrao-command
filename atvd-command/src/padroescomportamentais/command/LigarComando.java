package padroescomportamentais.command;

public class LigarComando implements Comando {
    private Lampada lampada;

    public LigarComando(Lampada lampada) {
        this.lampada = lampada;
    }

    public void executar() {
        this.lampada.ligar();
    }

    public void cancelar() {
        this.lampada.desligar();
    }
}