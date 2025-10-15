package br.senac.primeiropost;

public class Mensagem {

    private String autor;
    private String destino;
    private String texto;

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    @Override
    public String toString() {
        return "Mensagem{" +
                "autor='" + autor + '\'' +
                ", destino='" + destino + '\'' +
                ", texto='" + texto + '\'' +
                '}';
    }
}
