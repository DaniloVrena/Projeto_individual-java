package school.sptech;

/**
 * ENUM com comportamento: cada constante guarda a idade mínima e sabe validar uma idade.
 */
public enum ClassificacaoIndicativa {

  LIVRE(0),
  ANOS_10(10),
  ANOS_12(12),
  ANOS_14(14),
  ANOS_16(16),
  ANOS_18(18);

  private final Integer idadeMinima;

  ClassificacaoIndicativa(Integer idadeMinima) {
    this.idadeMinima = idadeMinima;
  }

  public Boolean permiteIdade(Integer idade) {
    return idade >= idadeMinima;
  }

  public Integer getIdadeMinima() {
    return idadeMinima;
  }
}
