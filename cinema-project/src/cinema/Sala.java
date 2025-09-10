public class Sala {
    private int capacidade;
    private int numero;

    public Sala() {}

    public Sala(int capacidade, int numero) {
        this.capacidade = capacidade;
        this.numero = numero;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
}
