package school.sptech.exception;

/**
 * Lançada quando a idade do cliente não atende à classificação indicativa do jogo.
 */
public class ClassificacaoIncompativelException extends RuntimeException {

  public ClassificacaoIncompativelException(String mensagem) {
    super(mensagem);
  }
}
