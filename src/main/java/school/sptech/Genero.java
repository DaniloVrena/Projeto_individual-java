package school.sptech;

/**
 * ENUM: conjunto fixo de gêneros de jogo, cada um com uma descrição.
 */
public enum Genero {

  AVENTURA("Exploração de mundos e narrativa"),
  PLATAFORMA("Saltos, obstáculos e fases"),
  CORRIDA("Competição em pistas"),
  RPG("Evolução de personagens e estratégia"),
  PUZZLE("Quebra-cabeças e raciocínio lógico");

  private final String descricao;

  Genero(String descricao) {
    this.descricao = descricao;
  }

  public String getDescricao() {
    return descricao;
  }
}
