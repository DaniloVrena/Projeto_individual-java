package school.sptech;

import school.sptech.exception.ClassificacaoIncompativelException;
import school.sptech.exception.PedidoInvalidoException;
import school.sptech.exception.ValorInexistenteException;

import java.util.ArrayList;
import java.util.List;

/**
 * COMPOSIÇÃO: a Loja é dona dos pedidos (a lista nasce e vive dentro dela).
 */
public class Loja {

  private String nome;
  private String cnpj;
  private List<Pedido> pedidos = new ArrayList<>();

  public Loja() {
  }

  public Loja(String nome, String cnpj) {
    this.nome = nome;
    this.cnpj = cnpj;
  }

  public void registrarPedido(Produto produto, Cliente cliente, Integer quantidade) {
    if (produto == null || cliente == null || quantidade == null) {
      throw new ValorInexistenteException("Produto, cliente e quantidade são obrigatórios");
    }
    if (quantidade <= 0) {
      throw new PedidoInvalidoException("A quantidade deve ser maior que zero");
    }
    if (produto instanceof Jogo jogo
        && !jogo.getClassificacao().permiteIdade(cliente.calcularIdade())) {
      throw new ClassificacaoIncompativelException(
          "O jogo " + jogo.getNome() + " exige idade mínima de "
              + jogo.getClassificacao().getIdadeMinima() + " anos");
    }
    pedidos.add(new Pedido(produto, cliente, quantidade));
  }

  public List<Pedido> buscarPorCpf(String cpf) {
    List<Pedido> encontrados = new ArrayList<>();
    for (Pedido pedido : pedidos) {
      if (pedido.getCliente().getCpf().equals(cpf)) {
        encontrados.add(pedido);
      }
    }
    return encontrados;
  }

  public Double calcularFaturamentoTotal() {
    Double total = 0.0;
    for (Pedido pedido : pedidos) {
      total += pedido.calcularValorLiquido();
    }
    return total;
  }

  public Double calcularTotalGasto(String cpf) {
    Double total = 0.0;
    for (Pedido pedido : buscarPorCpf(cpf)) {
      total += pedido.calcularValorLiquido();
    }
    return total;
  }

  public List<Pedido> buscarPedidosDeJogos() {
    List<Pedido> jogos = new ArrayList<>();
    for (Pedido pedido : pedidos) {
      if (pedido.getProduto() instanceof Jogo) {
        jogos.add(pedido);
      }
    }
    return jogos;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public String getCnpj() {
    return cnpj;
  }

  public void setCnpj(String cnpj) {
    this.cnpj = cnpj;
  }

  public List<Pedido> getPedidos() {
    return pedidos;
  }

  public void setPedidos(List<Pedido> pedidos) {
    this.pedidos = pedidos;
  }
}
