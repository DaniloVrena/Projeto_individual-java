package school.sptech;

import school.sptech.exception.ClassificacaoIncompativelException;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

public class Main {

  private static String moeda(Double valor) {
    return String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f", valor);
  }

  public static void main(String[] args) {
    // Valores e classificações fictícios, apenas para demonstração
    Loja loja = new Loja("Nintendo Store Demo", "12345678000199");

    Console switchConsole = new Console("Nintendo Switch OLED", 2500.0, "OLED", 64);
    Jogo mario = new Jogo("Mario Kart 8 Deluxe", 300.0, Genero.CORRIDA, ClassificacaoIndicativa.LIVRE, true);
    Jogo zelda = new Jogo("The Legend of Zelda", 350.0, Genero.AVENTURA, ClassificacaoIndicativa.ANOS_12, false);
    Jogo adulto = new Jogo("Jogo para maiores", 280.0, Genero.RPG, ClassificacaoIndicativa.ANOS_18, true);
    Acessorio controle = new Acessorio("Pro Controller", 450.0, "Nintendo Switch");

    Cliente ana = new Cliente("Ana Souza", "11122233344", LocalDate.of(2000, 5, 10));
    Cliente leo = new Cliente("Leo Lima", "55566677788", LocalDate.now().minusYears(13));

    loja.registrarPedido(switchConsole, ana, 1);
    loja.registrarPedido(mario, ana, 3);
    loja.registrarPedido(zelda, leo, 1);
    loja.registrarPedido(controle, ana, 2);

    try {
      loja.registrarPedido(adulto, leo, 1);
    } catch (ClassificacaoIncompativelException e) {
      System.out.println("Pedido recusado: " + e.getMessage());
    }

    System.out.println("\n=== Pedidos da loja (polimorfismo em ação) ===");
    for (Pedido pedido : loja.getPedidos()) {
      System.out.println(pedido.getProduto().getNome() + " x" + pedido.getQuantidade()
          + " | preço final: " + moeda(pedido.calcularPrecoFinal())
          + " | desconto: " + moeda(pedido.calcularDesconto())
          + " | líquido: " + moeda(pedido.calcularValorLiquido()));
    }

    System.out.println("\n=== Consultas ===");
    System.out.println("Faturamento total: " + moeda(loja.calcularFaturamentoTotal()));
    System.out.println("Total gasto por Ana: " + moeda(loja.calcularTotalGasto(ana.getCpf())));
    List<Pedido> jogos = loja.buscarPedidosDeJogos();
    System.out.println("Pedidos de jogos: " + jogos.size());

    System.out.println("\n=== Enums ===");
    for (Genero genero : Genero.values()) {
      System.out.println(genero + " -> " + genero.getDescricao());
    }
    System.out.println("Leo (13 anos) pode jogar ANOS_16? " + ClassificacaoIndicativa.ANOS_16.permiteIdade(leo.calcularIdade()));
  }
}
