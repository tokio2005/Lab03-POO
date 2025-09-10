import java.time.LocalDateTime;

public class Sessao {
    private LocalDateTime dataHora;
    private boolean encerrada;
    private Filme filme;
    private Sala sala;

    public Sessao() {}

    public Sessao(LocalDateTime dataHora, Filme filme, Sala sala) {
        this.dataHora = dataHora;
        this.filme = filme;
        this.sala = sala;
        this.encerrada = false;
    }

    public void encerrarSessao() {
        this.encerrada = true;
    }

    public boolean isDisponivel() {
        return !encerrada;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public boolean isEncerrada() {
        return encerrada;
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }
}
