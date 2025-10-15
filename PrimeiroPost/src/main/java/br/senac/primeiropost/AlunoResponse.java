package br.senac.primeiropost;

public class AlunoResponse {

    private String nomeAluno;
    private Boolean maiorIdade;

    public AlunoResponse(String nomeAluno, Boolean maiorIdade) {
        this.nomeAluno = nomeAluno;
        this.maiorIdade = maiorIdade;
    }

    public String getNomeAluno() {
        return nomeAluno;
    }

    public void setNomeAluno(String nomeAluno) {
        this.nomeAluno = nomeAluno;
    }

    public Boolean getMaiorIdade() {
        return maiorIdade;
    }

    public void setMaiorIdade(Boolean maiorIdade) {
        this.maiorIdade = maiorIdade;
    }

    @Override
    public String toString() {
        return "AlunoResponse{" +
                "nomeAluno='" + nomeAluno + '\'' +
                ", maiorIdade=" + maiorIdade +
                '}';
    }


}
