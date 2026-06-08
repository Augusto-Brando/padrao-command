package padroescomportamentais.command;

public class Lampada {
    private String situacao;

    public String getSituacao() {
        return situacao;
    }

    public void ligar() {
        this.situacao = "Lampada ligada";
    }

    public void desligar() {
        this.situacao = "Lampada desligada";
    }
}