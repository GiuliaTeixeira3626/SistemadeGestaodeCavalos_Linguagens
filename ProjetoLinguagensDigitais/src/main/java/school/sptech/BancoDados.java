package school.sptech;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BancoDados {

    private static final String URL = "jdbc:h2:./haras_db;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASS = "";

    public BancoDados() {
        criarTabelas();
    }

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    private void criarTabelas() {
        try (Connection conn = conectar(); Statement stmt = conn.createStatement()) {
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS proprietario (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nome VARCHAR(100) NOT NULL,
                    cpf VARCHAR(14) NOT NULL,
                    telefone VARCHAR(20)
                );
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS modalidade (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nome VARCHAR(60) NOT NULL,
                    categoria VARCHAR(50) NOT NULL
                );
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS cavalo (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nome VARCHAR(100) NOT NULL,
                    raca VARCHAR(60) NOT NULL,
                    idade INT NOT NULL,
                    valor_base DOUBLE NOT NULL,
                    tipo VARCHAR(20) NOT NULL,
                    proprietario_id INT,
                    pai_campeao VARCHAR(100),
                    mae_campea VARCHAR(100),
                    taxa_cobertura DOUBLE,
                    CONSTRAINT fk_prop FOREIGN KEY (proprietario_id) REFERENCES proprietario(id)
                );
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS premiacao (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nome_evento VARCHAR(100) NOT NULL,
                    colocacao INT NOT NULL,
                    valor_premio DOUBLE NOT NULL,
                    cavalo_id INT NOT NULL,
                    modalidade_id INT NOT NULL,
                    CONSTRAINT fk_cav FOREIGN KEY (cavalo_id) REFERENCES cavalo(id),
                    CONSTRAINT fk_mod FOREIGN KEY (modalidade_id) REFERENCES modalidade(id)
                );
            """);
        } catch (SQLException e) {
            System.err.println("Erro ao inicializar tabelas: " + e.getMessage());
        }
    }

    // ==========================================
    // PROPRIETÁRIO
    // ==========================================
    public void cadastrarProprietario(Proprietario p) {
        String sql = "INSERT INTO proprietario (nome, cpf, telefone) VALUES (?, ?, ?)";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNome());
            ps.setString(2, p.getCpf());
            ps.setString(3, p.getTelefone());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) p.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar proprietario: " + e.getMessage());
        }
    }

    public List<Proprietario> listarProprietarios() {
        List<Proprietario> lista = new ArrayList<>();
        String sql = "SELECT * FROM proprietario ORDER BY id";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Proprietario(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("telefone")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar proprietarios: " + e.getMessage());
        }
        return lista;
    }

    // ==========================================
    // MODALIDADE
    // ==========================================
    public void cadastrarModalidade(Modalidade m) {
        String sql = "INSERT INTO modalidade (nome, categoria) VALUES (?, ?)";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, m.getNome());
            ps.setString(2, m.getCategoria());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) m.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar modalidade: " + e.getMessage());
        }
    }

    public List<Modalidade> listarModalidades() {
        List<Modalidade> lista = new ArrayList<>();
        String sql = "SELECT * FROM modalidade ORDER BY id";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Modalidade(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("categoria")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar modalidades: " + e.getMessage());
        }
        return lista;
    }

    // ==========================================
    // CAVALO E CAVALO MATRIZ (POLIMORFISMO E HERANÇA)
    // ==========================================
    public void cadastrarCavalo(Cavalo c) {
        String sql = """
            INSERT INTO cavalo (nome, raca, idade, valor_base, tipo, proprietario_id, pai_campeao, mae_campea, taxa_cobertura)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getNome());
            ps.setString(2, c.getRaca());
            ps.setInt(3, c.getIdade());
            ps.setDouble(4, c.getValorBase());
            ps.setString(5, c.getTipo());

            if (c.getProprietarioId() != null) {
                ps.setInt(6, c.getProprietarioId());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            if (c instanceof CavaloMatriz m) {
                ps.setString(7, m.getPaiCampeao());
                ps.setString(8, m.getMaeCampea());
                ps.setDouble(9, m.getTaxaCobertura() != null ? m.getTaxaCobertura() : 0.0);
            } else {
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.DOUBLE);
            }

            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) c.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar cavalo: " + e.getMessage());
        }
    }

    public List<Cavalo> listarCavalos() {
        List<Cavalo> lista = new ArrayList<>();
        String sql = "SELECT * FROM cavalo ORDER BY id";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(construirCavalo(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar cavalos: " + e.getMessage());
        }
        return lista;
    }

    public List<Cavalo> buscarCavalosPorNome(String termo) {
        List<Cavalo> lista = new ArrayList<>();
        String sql = "SELECT * FROM cavalo WHERE LOWER(nome) LIKE ? ORDER BY nome";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + (termo != null ? termo.toLowerCase() : "") + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(construirCavalo(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar cavalos: " + e.getMessage());
        }
        return lista;
    }

    private Cavalo construirCavalo(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nome = rs.getString("nome");
        String raca = rs.getString("raca");
        int idade = rs.getInt("idade");
        double valorBase = rs.getDouble("valor_base");
        Integer propId = (Integer) rs.getObject("proprietario_id");
        String tipo = rs.getString("tipo");

        if ("MATRIZ_CAMPEAO".equalsIgnoreCase(tipo)) {
            String pai = rs.getString("pai_campeao");
            String mae = rs.getString("mae_campea");
            double taxa = rs.getDouble("taxa_cobertura");
            return new CavaloMatriz(id, nome, raca, idade, valorBase, propId, pai, mae, taxa);
        }

        return new Cavalo(id, nome, raca, idade, valorBase, propId);
    }

    // ==========================================
    // PREMIAÇÃO
    // ==========================================
    public void cadastrarPremiacao(Premiacao p) {
        String sql = "INSERT INTO premiacao (nome_evento, colocacao, valor_premio, cavalo_id, modalidade_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNomeEvento());
            ps.setInt(2, p.getColocacao());
            ps.setDouble(3, p.getValorPremio());
            ps.setInt(4, p.getCavaloId());
            ps.setInt(5, p.getModalidadeId());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) p.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar premiacao: " + e.getMessage());
        }
    }

    public List<Premiacao> listarPremiacoes() {
        List<Premiacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM premiacao ORDER BY id";
        try (Connection conn = conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Premiacao(
                        rs.getInt("id"),
                        rs.getString("nome_evento"),
                        rs.getInt("colocacao"),
                        rs.getDouble("valor_premio"),
                        rs.getInt("cavalo_id"),
                        rs.getInt("modalidade_id")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar premiacoes: " + e.getMessage());
        }
        return lista;
    }
}
