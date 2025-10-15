package sp.senac.cadastro.pessoa.controller.requests;

public class PessoaRequest {

    private String nome;
    private Integer idade;
    private Long documento;

    public PessoaRequest(String nome, Integer idade, Long documento) {
        this.nome = nome;
        this.idade = idade;
        this.documento = documento;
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

    public Long getDocumento() {
        return documento;
    }

    public void setDocumento(Long documento) {
        this.documento = documento;
    }

    @Override
    public String toString() {
        return "PessoaRequest{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", documento=" + documento +
                '}';
    }


}
