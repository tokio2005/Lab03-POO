public class Ingresso {
    private String codigo;
    private EnumTipoIngresso tipo;
    private double preco;

    public Ingresso() {}

    public Ingresso(String codigo, EnumTipoIngresso tipo, double preco) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.preco = preco;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public EnumTipoIngresso getTipo() {
        return tipo;
    }

    public void setTipo(EnumTipoIngresso tipo) {
        this.tipo = tipo;
    }
}
