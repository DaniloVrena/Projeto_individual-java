package school.sptech;

/**
 * HERANÇA: Acessorio é um Produto (controles, cases, amiibos...). Preço final = preço x quantidade.
 */
public class Acessorio extends Produto {

  private String compatibilidade;

  public Acessorio() {
  }

  public Acessorio(String nome, Double precoBase, String compatibilidade) {
    super(nome, precoBase);
    this.compatibilidade = compatibilidade;
  }

  @Override
  public Double calcularPrecoFinal(Integer quantidade) {
    return getPrecoBase() * quantidade;
  }

  public String getCompatibilidade() {
    return compatibilidade;
  }

  public void setCompatibilidade(String compatibilidade) {
    this.compatibilidade = compatibilidade;
  }
}
