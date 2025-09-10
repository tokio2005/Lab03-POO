public class Funcionario {
    private String nome;
    private String idFuncionario;

    public Funcionario() {}

    public Funcionario(String nome, String idFuncionario) {
        this.nome = nome;
        this.idFuncionario = idFuncionario;
    }

    public Ingresso venderIngresso(Cliente cliente, Sessao sessao, EnumTipoIngresso tipo) {
        return cliente.comprarIngresso(sessao, tipo);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getIdFuncionario() {
        return idFuncionario;
    }

    public void setIdFuncionario(String idFuncionario) {
        this.idFuncionario = idFuncionario;
    }
}
