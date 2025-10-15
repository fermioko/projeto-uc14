package com.senac.exerciciohtttp.controller;

public class PessoaModel {

    private Integer id;
    private String nome;
    private Integer idade;
    private String nacionalidade;
    private String cpf;
    private Integer estadoCivil; //(0-Solteiro, 1-Casado, 2-Metade da Laranja)
    private Integer sexo;//(0-Feminino, 1-Masculino, 2-Outros)
    private Double altura;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Integer getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(Integer estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public Integer getSexo() {
        return sexo;
    }

    public void setSexo(Integer sexo) {
        this.sexo = sexo;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", idade=" + idade +
                ", nacionalidade='" + nacionalidade + '\'' +
                ", cpf='" + cpf + '\'' +
                ", estadoCivil=" + estadoCivil +
                ", sexo=" + sexo +
                ", altura=" + altura +
                '}';
    }
}
/*
nome (String)
idade (Integer)
nacionalidade (String)
cpf (String)
estado civil (Integer, 0 Solteiro, 1 Casado, 2 Metade da Laranja)
sexo (Integer, 0 Feminino, 1 Masculino, 2 Outros)
altura (Doble)
Imprimir o objeto (Substituir o toString())
retornar 200 - OK
*/