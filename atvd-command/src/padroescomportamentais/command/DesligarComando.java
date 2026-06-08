package padroescomportamentais.command;

public class DesligarComando implements Comando {
    private Lampada lampada;

    public DesligarComando(Lampada lampada) {
        this.lampada = lampada;
    }

    public void executar() {
        this.lampada.desligar();
    }

    public void cancelar() {
        this.lampada.ligar();
    }
}