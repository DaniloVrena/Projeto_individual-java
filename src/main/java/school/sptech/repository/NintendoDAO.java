
package school.sptech.repository;

import school.sptech.*;
import school.sptech.database.Conexao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class NintendoDAO {

    // CADASTRAR CLIENTE
    public void salvarCliente(Cliente cliente) throws SQLException {

        String sql = """
                INSERT INTO cliente (cpf, nome, data_nascimento)
                VALUES (?, ?, ?)
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, cliente.getCpf());
            ps.setString(2, cliente.getNome());
            ps.setDate(3, Date.valueOf(cliente.getDataNascimento()));

            ps.executeUpdate();

            System.out.println("Cliente cadastrado com sucesso!");
        }
    }

    // CADASTRAR PRODUTO E SUA ESPECIALIZAÇÃO
    public void salvarProduto(Produto produto) throws SQLException {

        String tipo;

        if (produto instanceof Console) {
            tipo = "CONSOLE";
        } else if (produto instanceof Jogo) {
            tipo = "JOGO";
        } else if (produto instanceof Acessorio) {
            tipo = "ACESSORIO";
        } else {
            throw new IllegalArgumentException("Tipo de produto inválido");
        }

        String sqlProduto = """
                INSERT INTO produto (nome, preco_base, tipo)
                VALUES (?, ?, ?)
                """;

        try (Connection conexao = Conexao.conectar()) {

            conexao.setAutoCommit(false);

            try {
                int produtoId;

                try (PreparedStatement ps = conexao.prepareStatement(
                        sqlProduto, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setString(1, produto.getNome());
                    ps.setDouble(2, produto.getPrecoBase());
                    ps.setString(3, tipo);

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (!rs.next()) {
                            throw new SQLException("ID do produto não foi gerado");
                        }

                        produtoId = rs.getInt(1);
                    }
                }

                // CADASTRAR DADOS ESPECÍFICOS DO CONSOLE
                if (produto instanceof Console console) {

                    String sql = """
                            INSERT INTO console
                            (produto_id, modelo, armazenamento_gb)
                            VALUES (?, ?, ?)
                            """;

                    try (PreparedStatement ps = conexao.prepareStatement(sql)) {
                        ps.setInt(1, produtoId);
                        ps.setString(2, console.getModelo());
                        ps.setInt(3, console.getArmazenamentoGb());
                        ps.executeUpdate();
                    }
                }

                // CADASTRAR DADOS ESPECÍFICOS DO JOGO
                else if (produto instanceof Jogo jogo) {

                    String sql = """
                            INSERT INTO jogo
                            (produto_id, genero, classificacao, digital)
                            VALUES (?, ?, ?, ?)
                            """;

                    try (PreparedStatement ps = conexao.prepareStatement(sql)) {
                        ps.setInt(1, produtoId);
                        ps.setString(2, jogo.getGenero().name());
                        ps.setString(3, jogo.getClassificacao().name());
                        ps.setBoolean(4, jogo.getDigital());
                        ps.executeUpdate();
                    }
                }

                // CADASTRAR DADOS ESPECÍFICOS DO ACESSÓRIO
                else if (produto instanceof Acessorio acessorio) {

                    String sql = """
                            INSERT INTO acessorio
                            (produto_id, compatibilidade)
                            VALUES (?, ?)
                            """;

                    try (PreparedStatement ps = conexao.prepareStatement(sql)) {
                        ps.setInt(1, produtoId);
                        ps.setString(2, acessorio.getCompatibilidade());
                        ps.executeUpdate();
                    }
                }

                conexao.commit();

                produto.setId(produtoId);

                System.out.println("Produto cadastrado com ID: " + produtoId);

            } catch (SQLException | RuntimeException e) {

                conexao.rollback();
                throw e;

            } finally {
                conexao.setAutoCommit(true);
            }
        }
    }

    // CADASTRAR PEDIDO
    public void salvarPedido(Pedido pedido) throws SQLException {

        String sql = """
                INSERT INTO pedido
                (cliente_cpf, produto_id, quantidade)
                VALUES (?, ?, ?)
                """;

        if (pedido.getProduto().getId() == null) {
            throw new IllegalArgumentException(
                    "O produto precisa estar cadastrado antes do pedido"
            );
        }

        try (Connection conexao = Conexao.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, pedido.getCliente().getCpf());
            ps.setInt(2, pedido.getProduto().getId());
            ps.setInt(3, pedido.getQuantidade());

            ps.executeUpdate();

            System.out.println("Pedido cadastrado com sucesso!");
        }
    }
}
