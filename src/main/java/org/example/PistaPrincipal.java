package org.example;

public class PistaPrincipal implements Pista {
    private static PistaPrincipal instancia = new PistaPrincipal();

    private PistaPrincipal() {}

    public static PistaPrincipal getInstance() { return instancia; }

    public String receberPouso(String prefixo) {
        return "Pista principal liberada para pouso de " + prefixo;
    }

    public String receberDecolagem(String prefixo) {
        return "Pista principal liberada para decolagem de " + prefixo;
    }

    public String receberEmergencia(String mensagem) {
        return "Pista principal interditada para atender " + mensagem;
    }
}