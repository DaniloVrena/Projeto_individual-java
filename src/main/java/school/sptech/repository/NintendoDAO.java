
package school.sptech.repository;

import school.sptech.*;
import school.sptech.database.Conexao;

import java.math.BigDecimal;
import java.sql.*;

public class NintendoDAO {

    // ==========================================
    // CADASTRAR CLIENTE
    // ==========================================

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

            int linhas = ps.executeUpdate();

            if (linhas > 0) {
                System.out.println("Cliente salvo no banco com sucesso!");
            }
        }
    }

    // ==========================================
    // CADASTRAR PRODUTO
    // ==========================================

    public void salvarProduto(Produto produto) throws SQLException {

        String tipo;

        if (produto instanceof Console) {
            tipo = "CONSOLE";
        } else if (produto instanceof Jogo) {
            tipo = "JOGO";
        } else if (produto instanceof Acessorio) {
            tipo = "ACESSORIO";
        } else {
            throw new IllegalArgumentException("Tipo de produto inválido!");
        }

        String sql = """
                INSERT INTO produto (nome, preco_base, tipo)
                VALUES (?, ?, ?)
                """;

        try (Connection conexao = Conexao.conectar()) {

            conexao.setAutoCommit(false);

            try {

                int produtoId;

                // INSERE NA TABELA PRODUTO
                try (PreparedStatement ps = conexao.prepareStatement(
                        sql, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setString(1, produto.getNome());
                    ps.setBigDecimal(
                            2,
                            BigDecimal.valueOf(produto.getPrecoBase())
                    );
                    ps.setString(3, tipo);

                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                    "Não foi possível gerar o ID do produto!"
                            );
                        }

                        produtoId = rs.getInt(1);
                    }
                }

                // INSERE NA TABELA CONSOLE
                if (produto instanceof Console console) {

                    String sqlConsole = """
                            INSERT INTO console
                            (produto_id, modelo, armazenamento_gb)
                            VALUES (?, ?, ?)
                            """;

                    try (PreparedStatement ps =
                                 conexao.prepareStatement(sqlConsole)) {

                        ps.setInt(1, produtoId);
                        ps.setString(2, console.getModelo());
                        ps.setInt(3, console.getArmazenamentoGb());

                        ps.executeUpdate();
                    }
                }

                // INSERE NA TABELA JOGO
                else if (produto instanceof Jogo jogo) {

                    String sqlJogo = """
                            INSERT INTO jogo
                            (produto_id, genero, classificacao, digital)
                            VALUES (?, ?, ?, ?)
                            """;

                    try (PreparedStatement ps =
                                 conexao.prepareStatement(sqlJogo)) {

                        ps.setInt(1, produtoId);
                        ps.setString(2, jogo.getGenero().name());
                        ps.setString(3, jogo.getClassificacao().name());
                        ps.setBoolean(4, jogo.getDigital());

                        ps.executeUpdate();
                    }
                }

                // INSERE NA TABELA ACESSORIO
                else if (produto instanceof Acessorio acessorio) {

                    String sqlAcessorio = """
                            INSERT INTO acessorio
                            (produto_id, compatibilidade)
                            VALUES (?, ?)
                            """;

                    try (PreparedStatement ps =
                                 conexao.prepareStatement(sqlAcessorio)) {

                        ps.setInt(1, produtoId);
                        ps.setString(2, acessorio.getCompatibilidade());

                        ps.executeUpdate();
                    }
                }

                conexao.commit();
                produto.setId(produtoId);

                System.out.println(
                        "Produto cadastrado com sucesso! ID: " + produtoId
                );

            } catch (SQLException | RuntimeException e) {

                conexao.rollback();
                throw e;

            } finally {

                conexao.setAutoCommit(true);
            }
        }
    }

    // ==========================================
    // BUSCAR CLIENTE PELO CPF
    // ==========================================

    public Cliente buscarCliente(String cpf) throws SQLException {

        String sql = """
                SELECT cpf, nome, data_nascimento
                FROM cliente
                WHERE cpf = ?
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, cpf);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Cliente(
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getDate("data_nascimento").toLocalDate()
                    );
                }
            }
        }

        throw new IllegalArgumentException("Cliente não encontrado!");
    }

    // ==========================================
    // BUSCAR PRODUTO PELO ID
    // ==========================================

    public Produto buscarProduto(int id) throws SQLException {

        String sql = """
                SELECT id, nome, preco_base, tipo
                FROM produto
                WHERE id = ?
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {
                    throw new IllegalArgumentException(
                            "Produto não encontrado!"
                    );
                }

                String nome = rs.getString("nome");
                Double preco = rs.getBigDecimal("preco_base").doubleValue();
                String tipo = rs.getString("tipo");

                Produto produto;

                switch (tipo.toUpperCase()) {

                    case "CONSOLE":

                        String sqlConsole = """
                                SELECT modelo, armazenamento_gb
                                FROM console
                                WHERE produto_id = ?
                                """;

                        try (PreparedStatement psConsole =
                                     conexao.prepareStatement(sqlConsole)) {

                            psConsole.setInt(1, id);

                            try (ResultSet rsConsole =
                                         psConsole.executeQuery()) {

                                if (!rsConsole.next()) {
                                    throw new SQLException(
                                            "Dados do console não encontrados!"
                                    );
                                }

                                produto = new Console(
                                        nome,
                                        preco,
                                        rsConsole.getString("modelo"),
                                        rsConsole.getInt("armazenamento_gb")
                                );
                            }
                        }
                        break;

                    case "JOGO":

                        String sqlJogo = """
                                SELECT genero, classificacao, digital
                                FROM jogo
                                WHERE produto_id = ?
                                """;

                        try (PreparedStatement psJogo =
                                     conexao.prepareStatement(sqlJogo)) {

                            psJogo.setInt(1, id);

                            try (ResultSet rsJogo = psJogo.executeQuery()) {

                                if (!rsJogo.next()) {
                                    throw new SQLException(
                                            "Dados do jogo não encontrados!"
                                    );
                                }

                                produto = new Jogo(
                                        nome,
                                        preco,
                                        Genero.valueOf(
                                                rsJogo.getString("genero")
                                        ),
                                        ClassificacaoIndicativa.valueOf(
                                                rsJogo.getString("classificacao")
                                        ),
                                        rsJogo.getBoolean("digital")
                                );
                            }
                        }
                        break;

                    case "ACESSORIO":

                        String sqlAcessorio = """
                                SELECT compatibilidade
                                FROM acessorio
                                WHERE produto_id = ?
                                """;

                        try (PreparedStatement psAcessorio =
                                     conexao.prepareStatement(sqlAcessorio)) {

                            psAcessorio.setInt(1, id);

                            try (ResultSet rsAcessorio =
                                         psAcessorio.executeQuery()) {

                                if (!rsAcessorio.next()) {
                                    throw new SQLException(
                                            "Dados do acessório não encontrados!"
                                    );
                                }

                                produto = new Acessorio(
                                        nome,
                                        preco,
                                        rsAcessorio.getString("compatibilidade")
                                );
                            }
                        }
                        break;

                    default:
                        throw new SQLException("Tipo de produto desconhecido!");
                }

                produto.setId(id);

                return produto;
            }
        }
    }

    // ==========================================
    // CADASTRAR PEDIDO
    // ==========================================

    public void salvarPedido(Pedido pedido) throws SQLException {

        String sql = """
                INSERT INTO pedido
                (cliente_cpf, produto_id, quantidade)
                VALUES (?, ?, ?)
                """;

        if (pedido == null ||
                pedido.getCliente() == null ||
                pedido.getProduto() == null ||
                pedido.getQuantidade() == null ||
                pedido.getQuantidade() <= 0) {

            throw new IllegalArgumentException("Pedido inválido!");
        }

        if (pedido.getProduto().getId() == null) {
            throw new IllegalArgumentException(
                    "O produto ainda não está cadastrado no banco!"
            );
        }

        try (Connection conexao = Conexao.conectar();
             PreparedStatement ps = conexao.prepareStatement(sql)) {

            ps.setString(1, pedido.getCliente().getCpf());
            ps.setInt(2, pedido.getProduto().getId());
            ps.setInt(3, pedido.getQuantidade());

            int linhas = ps.executeUpdate();

            if (linhas > 0) {
                System.out.println("Pedido cadastrado com sucesso!");
            }
        }
    }
}
