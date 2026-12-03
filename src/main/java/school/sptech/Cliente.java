package school.sptech;

import school.sptech.exception.ClienteInvalidoException;

import java.time.LocalDate;
import java.time.Period;

/**
 * ENCAPSULAMENTO: atributos privados, acesso por getters/setters e validação no construtor.
 */
public class Cliente {

  private String nome;
  private String cpf;
  private LocalDate dataNascimento;

  public Cliente() {
  }

  public Cliente(String nome, String cpf, LocalDate dataNascimento) {
    if (nome == null || nome.isBlank()) {
      throw new ClienteInvalidoException("O nome do cliente não pode ser nulo ou vazio");
    }
    if (cpf == null || !cpf.matches("\\d{11}")) {
      throw new ClienteInvalidoException("O CPF deve conter exatamente 11 dígitos");
    }
    if (dataNascimento == null || dataNascimento.isAfter(LocalDate.now())) {
      throw new ClienteInvalidoException("A data de nascimento não pode ser nula ou futura");
    }
    this.nome = nome;
    this.cpf = cpf;
    this.dataNascimento = dataNascimento;
  }

  public Integer calcularIdade() {
    return Period.between(dataNascimento, LocalDate.now()).getYears();
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public String getCpf() {
    return cpf;
  }

  public void setCpf(String cpf) {
    this.cpf = cpf;
  }

  public LocalDate getDataNascimento() {
    return dataNascimento;
  }

  public void setDataNascimento(LocalDate dataNascimento) {
    this.dataNascimento = dataNascimento;
  }
}
