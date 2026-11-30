package org.example;

public class Torre {
    private static Torre instancia = new Torre();

    private Torre() {}

    public static Torre getInstance() { return instancia; }

    public String receberChamadoEmergencial(String mensagem) {
        return "Mayday, mayday! \n" +
                ">>" + PistaPrincipal.getInstance().receberEmergencia(mensagem);
    }

    public String receberPedidoPouso(String prefixo) {
        return "Torre de controle recebeu o pedido. \n" +
                ">>" + PistaPrincipal.getInstance().receberPouso(prefixo);
    }

    public String receberPedidoDecolagem(String prefixo) {
        return "Torre de controle recebeu o pedido. \n" +
                ">>" + PistaPrincipal.getInstance().receberDecolagem(prefixo);
    }
}