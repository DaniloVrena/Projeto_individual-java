package school.sptech;

/**
 * Relaciona um Produto a um Cliente. Não sabe QUAL tipo de produto é: só chama os métodos
 * da classe abstrata e o Java executa a versão correta (POLIMORFISMO).
 */
public class Pedido {

  private Produto produto;
  private Cliente cliente;
  private Integer quantidade;

  public Pedido() {
  }

  public Pedido(Produto produto, Cliente cliente, Integer quantidade) {
    this.produto = produto;
    this.cliente = cliente;
    this.quantidade = quantidade;
  }

  public void adicionarUnidade() {
    quantidade++;
  }

  public Double calcularPrecoFinal() {
    return produto.calcularPrecoFinal(quantidade);
  }

  public Double calcularDesconto() {
    return produto.calcularDesconto(quantidade);
  }

  public Double calcularValorLiquido() {
    return produto.calcularValorLiquido(quantidade);
  }

  public Produto getProduto() {
    return produto;
  }

  public void setProduto(Produto produto) {
    this.produto = produto;
  }

  public Cliente getCliente() {
    return cliente;
  }

  public void setCliente(Cliente cliente) {
    this.cliente = cliente;
  }

  public Integer getQuantidade() {
    return quantidade;
  }

  public void setQuantidade(Integer quantidade) {
    this.quantidade = quantidade;
  }
}
