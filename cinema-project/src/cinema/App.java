import java.time.LocalDateTime;

public class App {
    public static void main(String[] args) {
        // Criando o cinema
        Cinema cinema = new Cinema("CineTech", "Rua das Flores, 123");

        // Criando salas
        Sala sala1 = new Sala(100, 1);
        Sala sala2 = new Sala(80, 2);
        cinema.adicionarSala(sala1);
        cinema.adicionarSala(sala2);

        // Criando filmes
        Filme filme1 = new Filme("Matrix", 136);
        Filme filme2 = new Filme("O Senhor dos Anéis", 178);

        // Criando sessões
        Sessao sessao1 = new Sessao(LocalDateTime.of(2025, 9, 10, 20, 0), filme1, sala1);
        Sessao sessao2 = new Sessao(LocalDateTime.of(2025, 9, 11, 21, 0), filme2, sala2);

        // Criando cliente e funcionário
        Cliente cliente = new Cliente("João da Silva", "12345678900");
        Funcionario funcionario = new Funcionario("Maria Souza", "F001");

        // Cliente compra ingresso com intermediação do funcionário
        Ingresso ingresso1 = funcionario.venderIngresso(cliente, sessao1, EnumTipoIngresso.INTEIRA);
        Ingresso ingresso2 = funcionario.venderIngresso(cliente, sessao2, EnumTipoIngresso.MEIA);

        // Exibir resultados
        System.out.println("Cinema: " + cinema.getNome() + " - " + cinema.getEndereco());
        System.out.println("Salas registradas: " + cinema.getSalas().size());

        System.out.println("\nCliente: " + cliente.getNome() + " (" + cliente.getDocumento() + ")");
        System.out.println("Funcionário responsável: " + funcionario.getNome());

        if (ingresso1 != null) {
            System.out.println("\nIngresso 1");
            System.out.println("Sessão: " + sessao1.getFilme().getTitulo() + " - Sala " + sessao1.getSala().getNumero());
            System.out.println("Tipo: " + ingresso1.getTipo());
            System.out.println("Preço: R$ " + ingresso1.getPreco());
        }

        if (ingresso2 != null) {
            System.out.println("\nIngresso 2");
            System.out.println("Sessão: " + sessao2.getFilme().getTitulo() + " - Sala " + sessao2.getSala().getNumero());
            System.out.println("Tipo: " + ingresso2.getTipo());
            System.out.println("Preço: R$ " + ingresso2.getPreco());
        }

        // Encerrando uma sessão
        sessao1.encerrarSessao();
        System.out.println("\nSessão de " + sessao1.getFilme().getTitulo() + " encerrada? " + sessao1.isEncerrada());

        // Tentando comprar ingresso para sessão encerrada
        Ingresso ingresso3 = funcionario.venderIngresso(cliente, sessao1, EnumTipoIngresso.MEIA);
        if (ingresso3 == null) {
            System.out.println("\nNão foi possível comprar ingresso: sessão encerrada!");
        }
    }
}
