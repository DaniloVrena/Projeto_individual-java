package school.sptech;

import school.sptech.exception.ProdutoInvalidoException;

/**
 * ABSTRAÇÃO: classe abstrata que define o que todo produto da loja Nintendo possui e faz.
 * O cálculo do preço final muda de produto para produto, então é um método abstrato.
 */
public abstract class Produto {

  private static final Integer QUANTIDADE_PARA_DESCONTO = 3;
  private static final Double PERCENTUAL_DESCONTO = 0.10;

  private String nome;
  private Double precoBase;
  private Integer id;

  public Produto() {
  }

  public Produto(String nome, Double precoBase) {
    if (nome == null || nome.isBlank()) {
      throw new ProdutoInvalidoException("O nome do produto não pode ser nulo ou vazio");
    }
    if (precoBase == null || precoBase <= 0) {
      throw new ProdutoInvalidoException("O preço base deve ser maior que zero");
    }
    this.nome = nome;
    this.precoBase = precoBase;
  }

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  // Cada subclasse implementa à sua maneira (POLIMORFISMO)
  public abstract Double calcularPrecoFinal(Integer quantidade);

  // Método concreto herdado por todas as subclasses
  public Double calcularDesconto(Integer quantidade) {
    if (quantidade >= QUANTIDADE_PARA_DESCONTO) {
      return calcularPrecoFinal(quantidade) * PERCENTUAL_DESCONTO;
    }
    return 0.0;
  }

  public Double calcularValorLiquido(Integer quantidade) {
    return calcularPrecoFinal(quantidade) - calcularDesconto(quantidade);
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public Double getPrecoBase() {
    return precoBase;
  }

  public void setPrecoBase(Double precoBase) {
    this.precoBase = precoBase;
  }

  @Override
  public String toString() {
    return nome;
  }
}
