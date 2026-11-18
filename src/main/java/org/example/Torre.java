package org.example;

public class Torre {
    private static Torre instancia = new Torre();

    private Torre() {}

    public static Torre getInstance() { return instancia; }

    public String receberChamadoEmergencial(String mensagem) {
        return "Mayday, mayday! \n" + mensagem;
    }

    public String receberPedidoPouso(String mensagem) {
        return "Mayday, mayday! \n" + mensagem;
    }

    public String receberPedidoDecolagem(String mensagem) {
        return "Mayday, mayday! \n" + mensagem;
    }
}
