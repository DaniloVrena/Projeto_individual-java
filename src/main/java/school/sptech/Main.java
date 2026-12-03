
package school.sptech;

import school.sptech.repository.NintendoDAO;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

  private static final Scanner scanner = new Scanner(System.in);
  private static final NintendoDAO dao = new NintendoDAO();

  public static void main(String[] args) {

    int opcao;

    do {
      System.out.println("\n================================");
      System.out.println("       NINTENDO STORE");
      System.out.println("================================");
      System.out.println("1 - Cadastrar cliente");
      System.out.println("2 - Cadastrar console");
      System.out.println("3 - Cadastrar jogo");
      System.out.println("4 - Cadastrar acessório");
      System.out.println("5 - Cadastrar pedido");
      System.out.println("0 - Sair");
      System.out.println("================================");
      System.out.print("Escolha uma opção: ");

      opcao = lerInteiro();

      try {
        switch (opcao) {

          case 1:
            cadastrarCliente();
            break;

          case 2:
            cadastrarConsole();
            break;

          case 3:
            cadastrarJogo();
            break;

          case 4:
            cadastrarAcessorio();
            break;

          case 5:
            cadastrarPedido();
            break;

          case 0:
            System.out.println("Obrigado por utilizar a Nintendo Store!");
            break;

          default:
            System.out.println("Opção inválida!");
        }

      } catch (SQLException | RuntimeException e) {
        System.out.println("Erro: " + e.getMessage());
      }

    } while (opcao != 0);

    scanner.close();
  }

  // CADASTRAR CLIENTE
  private static void cadastrarCliente() throws SQLException {

    System.out.println("\n--- CADASTRO DE CLIENTE ---");

    System.out.print("CPF: ");
    String cpf = scanner.nextLine();

    System.out.print("Nome: ");
    String nome = scanner.nextLine();

    System.out.print("Data de nascimento (AAAA-MM-DD): ");
    LocalDate dataNascimento = LocalDate.parse(scanner.nextLine());

    Cliente cliente = new Cliente(
            nome,
            cpf,
            dataNascimento
    );

    dao.salvarCliente(cliente);
  }

  // CADASTRAR CONSOLE
  private static void cadastrarConsole() throws SQLException {

    System.out.println("\n--- CADASTRO DE CONSOLE ---");

    System.out.print("Nome: ");
    String nome = scanner.nextLine();

    System.out.print("Preço base: ");
    double preco = Double.parseDouble(scanner.nextLine());

    System.out.print("Modelo: ");
    String modelo = scanner.nextLine();

    System.out.print("Armazenamento (GB): ");
    int armazenamento = lerInteiro();

    Console console = new Console(
            nome,
            preco,
            modelo,
            armazenamento
    );

    dao.salvarProduto(console);
  }

  // CADASTRAR JOGO
  private static void cadastrarJogo() throws SQLException {

    System.out.println("\n--- CADASTRO DE JOGO ---");

    System.out.print("Nome: ");
    String nome = scanner.nextLine();

    System.out.print("Preço base: ");
    double preco = Double.parseDouble(scanner.nextLine());

    System.out.println("Gêneros disponíveis:");

    for (Genero genero : Genero.values()) {
      System.out.println(genero.name());
    }

    System.out.print("Gênero: ");
    Genero genero = Genero.valueOf(scanner.nextLine().toUpperCase());

    System.out.println("Classificações disponíveis:");

    for (ClassificacaoIndicativa classificacao : ClassificacaoIndicativa.values()) {
      System.out.println(classificacao.name());
    }

    System.out.print("Classificação: ");
    ClassificacaoIndicativa classificacao =
            ClassificacaoIndicativa.valueOf(scanner.nextLine().toUpperCase());

    System.out.print("É digital? (S/N): ");
    boolean digital = scanner.nextLine().equalsIgnoreCase("S");

    Jogo jogo = new Jogo(
            nome,
            preco,
            genero,
            classificacao,
            digital
    );

    dao.salvarProduto(jogo);
  }

  // CADASTRAR ACESSÓRIO
  private static void cadastrarAcessorio() throws SQLException {

    System.out.println("\n--- CADASTRO DE ACESSÓRIO ---");

    System.out.print("Nome: ");
    String nome = scanner.nextLine();

    System.out.print("Preço base: ");
    double preco = Double.parseDouble(scanner.nextLine());

    System.out.print("Compatibilidade: ");
    String compatibilidade = scanner.nextLine();

    Acessorio acessorio = new Acessorio(
            nome,
            preco,
            compatibilidade
    );

    dao.salvarProduto(acessorio);
  }

  // CADASTRAR PEDIDO
  private static void cadastrarPedido() throws SQLException {

    System.out.println("\n--- CADASTRO DE PEDIDO ---");

    System.out.print("CPF do cliente: ");
    String cpf = scanner.nextLine();

    System.out.print("ID do produto: ");
    int produtoId = lerInteiro();

    System.out.print("Quantidade: ");
    int quantidade = lerInteiro();

    Cliente cliente = dao.buscarCliente(cpf);
    Produto produto = dao.buscarProduto(produtoId);

    Pedido pedido = new Pedido(
            produto,
            cliente,
            quantidade
    );

    dao.salvarPedido(pedido);
  }

  private static int lerInteiro() {
    return Integer.parseInt(scanner.nextLine());
  }
}
