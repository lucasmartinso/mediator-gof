import org.example.Aviao;
import org.example.Helicoptero;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VeiculoTest {
    @Test
    void deveSolicitarPousoAviao() {
        Aviao aviao = new Aviao("PR-GOL");
        assertEquals("Torre de controle recebeu o pedido. \n" +
                ">>Pista principal liberada para pouso de PR-GOL", aviao.solicitarPouso());
    }

    @Test
    void deveSolicitarDecolagemAviao() {
        Aviao aviao = new Aviao("PR-GOL");
        assertEquals("Torre de controle recebeu o pedido. \n" +
                ">>Pista principal liberada para decolagem de PR-GOL", aviao.solicitarDecolagem());
    }

    @Test
    void deveDeclararEmergenciaAviao() {
        Aviao aviao = new Aviao("PR-GOL");
        assertEquals("Mayday, mayday! \n" +
                ">>Pista principal interditada para atender PR-GOL: falha no motor", aviao.declararEmergencia("falha no motor"));
    }

    @Test
    void deveSolicitarPousoHelicoptero() {
        Helicoptero helicoptero = new Helicoptero("PP-SAMU");
        assertEquals("Torre de controle recebeu o pedido. \n" +
                ">>Pista principal liberada para pouso de PP-SAMU", helicoptero.solicitarPouso());
    }
}