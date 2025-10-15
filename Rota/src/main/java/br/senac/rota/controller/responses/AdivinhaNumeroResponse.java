package br.senac.rota.controller.responses;

public class AdivinhaNumeroResponse {

    private Integer numeroAleatorio;
    private String mensagem;

    public AdivinhaNumeroResponse(Integer numeroAleatorio, String mensagem) {
        this.numeroAleatorio = numeroAleatorio;
        this.mensagem = mensagem;
    }

    public Integer getNumeroAleatorio() {
        return numeroAleatorio;
    }

    public void setNumeroAleatorio(Integer numeroAleatorio) {
        this.numeroAleatorio = numeroAleatorio;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }




}
