package org.example;

public class Veiculo {
    private String prefixo;

    public Veiculo(String prefixo) {
        this.prefixo = prefixo;
    }

    public String getPrefixo() {
        return prefixo;
    }

    public String solicitarPouso() {
        return Torre.getInstance().receberPedidoPouso(this.prefixo);
    }

    public String solicitarDecolagem() {
        return Torre.getInstance().receberPedidoDecolagem(this.prefixo);
    }

    public String declararEmergencia(String mensagem) {
        return Torre.getInstance().receberChamadoEmergencial(this.prefixo + ": " + mensagem);
    }
}