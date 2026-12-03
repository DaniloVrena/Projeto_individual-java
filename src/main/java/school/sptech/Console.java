package school.sptech;

/**
 * HERANÇA: Console é um Produto. Acrescenta a garantia estendida ao preço final.
 */
public class Console extends Produto {

  private static final Double TAXA_GARANTIA = 0.05;

  private String modelo;
  private Integer armazenamentoGb;

  public Console() {
  }

  public Console(String nome, Double precoBase, String modelo, Integer armazenamentoGb) {
    super(nome, precoBase);
    this.modelo = modelo;
    this.armazenamentoGb = armazenamentoGb;
  }

  @Override
  public Double calcularPrecoFinal(Integer quantidade) {
    Double subtotal = getPrecoBase() * quantidade;
    return subtotal + (subtotal * TAXA_GARANTIA);
  }

  public String getModelo() {
    return modelo;
  }

  public void setModelo(String modelo) {
    this.modelo = modelo;
  }

  public Integer getArmazenamentoGb() {
    return armazenamentoGb;
  }

  public void setArmazenamentoGb(Integer armazenamentoGb) {
    this.armazenamentoGb = armazenamentoGb;
  }
}
