package padroescomportamentais.command;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TesteUnitarioCommand {

    @Test
    public void testLigarLampada() {
        Lampada lampada = new Lampada();
        ControleRemoto controle = new ControleRemoto();
        controle.executarComando(new LigarComando(lampada));
        assertEquals("Lampada ligada", lampada.getSituacao());
    }

    @Test
    public void testDesligarLampada() {
        Lampada lampada = new Lampada();
        ControleRemoto controle = new ControleRemoto();
        controle.executarComando(new DesligarComando(lampada));
        assertEquals("Lampada desligada", lampada.getSituacao());
    }

    @Test
    public void testCancelarUltimoComando() {
        Lampada lampada = new Lampada();
        ControleRemoto controle = new ControleRemoto();
        controle.executarComando(new LigarComando(lampada));
        controle.cancelarUltimoComando();
        assertEquals("Lampada desligada", lampada.getSituacao());
    }

    @Test
    public void testMultiplosComandos() {
        Lampada lampada = new Lampada();
        ControleRemoto controle = new ControleRemoto();
        controle.executarComando(new LigarComando(lampada));
        controle.executarComando(new DesligarComando(lampada));
        controle.executarComando(new LigarComando(lampada));
        assertEquals("Lampada ligada", lampada.getSituacao());
    }
}