package school.sptech.exception;

/**
 * Lançada quando os dados do produto são inválidos.
 */
public class ProdutoInvalidoException extends RuntimeException {

  public ProdutoInvalidoException(String mensagem) {
    super(mensagem);
  }
}
