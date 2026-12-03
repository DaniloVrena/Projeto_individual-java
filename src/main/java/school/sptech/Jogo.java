package school.sptech;

/**
 * HERANÇA: Jogo é um Produto. Usa dois ENUMs (Genero e ClassificacaoIndicativa).
 * Jogo físico paga frete; jogo digital não.
 */
public class Jogo extends Produto {

  private static final Double FRETE_FISICO = 20.0;

  private Genero genero;
  private ClassificacaoIndicativa classificacao;
  private Boolean digital;

  public Jogo() {
  }

  public Jogo(String nome, Double precoBase, Genero genero,
              ClassificacaoIndicativa classificacao, Boolean digital) {
    super(nome, precoBase);
    this.genero = genero;
    this.classificacao = classificacao;
    this.digital = digital;
  }

  @Override
  public Double calcularPrecoFinal(Integer quantidade) {
    Double subtotal = getPrecoBase() * quantidade;
    if (digital) {
      return subtotal;
    }
    return subtotal + FRETE_FISICO;
  }

  public Genero getGenero() {
    return genero;
  }

  public void setGenero(Genero genero) {
    this.genero = genero;
  }

  public ClassificacaoIndicativa getClassificacao() {
    return classificacao;
  }

  public void setClassificacao(ClassificacaoIndicativa classificacao) {
    this.classificacao = classificacao;
  }

  public Boolean getDigital() {
    return digital;
  }

  public void setDigital(Boolean digital) {
    this.digital = digital;
  }
}
