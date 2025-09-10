public class Cliente {
    private String nome;
    private String documento;

    public Cliente() {}

    public Cliente(String nome, String documento) {
        this.nome = nome;
        this.documento = documento;
    }

    public Ingresso comprarIngresso(Sessao sessao, EnumTipoIngresso tipo) {
        if(sessao.isDisponivel()) {
            double preco = (tipo == EnumTipoIngresso.MEIA) ? 15.0 : 30.0;
            return new Ingresso("ING" + System.currentTimeMillis(), tipo, preco);
        }
        return null;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }
}
