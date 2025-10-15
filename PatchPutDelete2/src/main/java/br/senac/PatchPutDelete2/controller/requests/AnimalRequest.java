package br.senac.PatchPutDelete2.controller.requests;

import jakarta.validation.constraints.*;

public class AnimalRequest {

    @NotBlank(message = "nome é obrigatório")
    @Size(max = 20, message = "nome pode ter no máximo 20 caracteres")
    private String nome;
    @NotBlank(message = "raca é obrigatório")
    @Size(max = 20, message = "raca pode ter no máximo 20 caracteres")
    private String raca;
    @NotNull(message = "anoNascimento é obrigatória")
    @Min(value = 2000, message = "anoNascimento mínima é 2000")
    @Max(value = 2025, message = "anoNascimento mínima é 2025")
    private Integer anoNascimento;
    @NotBlank(message = "cor é obrigatório")
    @Size(max = 20, message = "cor pode ter no máximo 20 caracteres")
    private String cor;
    @NotNull(message = "peso é obrigatória")
    private Double peso;
    @NotBlank(message = "nomeDono é obrigatório")
    @Size(max = 20, message = "nomeDono pode ter no máximo 20 caracteres")
    private String nomeDono;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public Integer getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(Integer anoNascimento) {
        this.anoNascimento = anoNascimento;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public String getNomeDono() {
        return nomeDono;
    }

    public void setNomeDono(String nomeDono) {
        this.nomeDono = nomeDono;
    }

    @Override
    public String toString() {
        return "AnimalRequest{" +
                "nome='" + nome + '\'' +
                ", raca='" + raca + '\'' +
                ", anoNascimento=" + anoNascimento +
                ", cor='" + cor + '\'' +
                ", peso=" + peso +
                ", nomeDono='" + nomeDono + '\'' +
                '}';
    }
}