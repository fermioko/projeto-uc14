package br.senac.rota.controller.responses;

public class JogoDadoResponse {

    private String vencedor;
    private String mensagem;

    public JogoDadoResponse(String vencedor, String mensagem) {
        this.vencedor = vencedor;
        this.mensagem = mensagem;
    }

    public String getVencedor() {
        return vencedor;
    }

    public void setVencedor(String vencedor) {
        this.vencedor = vencedor;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}
