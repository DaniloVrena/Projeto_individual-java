package school.sptech.exception;

/**
 * Lançada quando a quantidade do pedido é inválida.
 */
public class PedidoInvalidoException extends RuntimeException {

  public PedidoInvalidoException(String mensagem) {
    super(mensagem);
  }
}
