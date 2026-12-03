package school.sptech.exception;

/**
 * Lançada quando os dados do cliente são inválidos.
 */
public class ClienteInvalidoException extends RuntimeException {

  public ClienteInvalidoException(String mensagem) {
    super(mensagem);
  }
}
