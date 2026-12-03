package school.sptech.exception;

/**
 * Lançada quando um valor obrigatório é nulo.
 */
public class ValorInexistenteException extends RuntimeException {

  public ValorInexistenteException(String mensagem) {
    super(mensagem);
  }
}
