package com.mycompany.projeto_integrador;

import java.sql.*;
import java.util.HashSet;
import java.util.Set;

public class Conexao {
    private static final String SERVER_URL = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&useUnicode=true&characterEncoding=UTF-8&connectionCollation=utf8mb4_unicode_ci";
    private static final String URL = "jdbc:mysql://localhost:3306/quimicando?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&useUnicode=true&characterEncoding=UTF-8&connectionCollation=utf8mb4_unicode_ci";
    private static final String USER = "root";
    private static final String PASSWORD = "tinCTrom";

    public static String usuarioLogado;
    private static String ultimoErro = "";

    public static Connection conectar() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL nao encontrado.", e);
        }
        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("SET NAMES 'utf8mb4'");
            stmt.execute("SET CHARACTER SET utf8mb4");
        }
        return conn;
    }

    public static String getUltimoErro() {
        return ultimoErro;
    }

    public static class ProgressoUsuario {
        public int pontos;
        public int quizzesFeitos;
        public int sequencia;
        public int nivel;
        public int ranking;
        public String conquistas;
    }

    public static void inicializarBanco() {
        // FIX 1: vírgula adicionada antes de "apelido TEXT"
        String sql = "CREATE TABLE IF NOT EXISTS usuarios (" +
                     "id INT AUTO_INCREMENT PRIMARY KEY," +
                     "usuario VARCHAR(50) NOT NULL UNIQUE," +
                     "email VARCHAR(100) NOT NULL UNIQUE," +
                     "senha VARCHAR(255) NOT NULL," +
                     "apelido VARCHAR(50)," +
                     "pontos INT DEFAULT 0," +
                     "quizzes_feitos INT DEFAULT 0," +
                     "sequencia INT DEFAULT 0," +
                     "nivel INT DEFAULT 1)";

        ultimoErro = "";

        try (Connection conn = DriverManager.getConnection(SERVER_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE DATABASE IF NOT EXISTS quimicando CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
        } catch (SQLException e) {
            ultimoErro = e.getMessage();
            System.out.println("Erro ao criar banco MySQL: " + e.getMessage());
            return;
        }

        try (Connection conn = conectar(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            criarTabelaPerguntas(stmt);
            popularPerguntasIniciais(conn);
            try {
                stmt.execute("ALTER TABLE usuarios ADD COLUMN apelido VARCHAR(50)");
                System.out.println("Coluna apelido criada!");
            } catch (SQLException e) {
                // A coluna provavelmente já existe
            }

            // FIX 2: colunas corrigidas (era "login, senha", agora "usuario, email, senha")
            garantirColuna(stmt, "pontos", "INT DEFAULT 0");
            garantirColuna(stmt, "quizzes_feitos", "INT DEFAULT 0");
            garantirColuna(stmt, "sequencia", "INT DEFAULT 0");
            garantirColuna(stmt, "nivel", "INT DEFAULT 1");

            String check = "SELECT count(*) FROM usuarios";
            ResultSet rs = stmt.executeQuery(check);
            if (rs.next() && rs.getInt(1) == 0) {
                stmt.execute("INSERT INTO usuarios (usuario, email, senha) VALUES ('admin', 'admin@etec', '2026etec')");
                System.out.println("Usuário padrão 'admin' criado!");
            }
        } catch (SQLException e) {
            ultimoErro = e.getMessage();
            System.out.println("Erro ao inicializar MySQL: " + e.getMessage());
        }
    }

    private static void criarTabelaPerguntas(Statement stmt) throws SQLException {
        stmt.execute("CREATE TABLE IF NOT EXISTS perguntas (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "enunciado TEXT NOT NULL," +
                "dificuldade VARCHAR(20) NOT NULL," +
                "alternativa_a VARCHAR(255) NOT NULL," +
                "alternativa_b VARCHAR(255) NOT NULL," +
                "alternativa_c VARCHAR(255) NOT NULL," +
                "alternativa_d VARCHAR(255) NOT NULL," +
                "alternativa_correta CHAR(1) NOT NULL," +
                "nome_imagem VARCHAR(255)," +
                "imagem BLOB," +
                "criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP) " +
                "DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci");
    }

    private static void popularPerguntasIniciais(Connection conn) throws SQLException {
        String check = "SELECT count(*) FROM perguntas";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(check)) {
            if (rs.next() && rs.getInt(1) > 0) {
                return;
            }
        }

        String sql = "INSERT INTO perguntas (enunciado, dificuldade, alternativa_a, alternativa_b, alternativa_c, alternativa_d, alternativa_correta) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            inserirPerguntaPadrao(pstmt, "Qual e o simbolo quimico da agua?", "FACIL", "H2O", "CO2", "O2", "NaCl", "A");
            inserirPerguntaPadrao(pstmt, "Qual partícula tem carga negativa?", "FACIL", "Proton", "Neutron", "Eletron", "Nucleo", "C");
            inserirPerguntaPadrao(pstmt, "Qual escala mede acidez e basicidade?", "FACIL", "pH", "Kelvin", "Newton", "Pascal", "A");
            inserirPerguntaPadrao(pstmt, "Qual gas e essencial para a respiracao humana?", "FACIL", "Hidrogenio", "Oxigenio", "Nitrogenio", "Helio", "B");
            inserirPerguntaPadrao(pstmt, "Qual e o simbolo do sodio?", "FACIL", "So", "S", "Na", "Sd", "C");
            inserirPerguntaPadrao(pstmt, "Qual ligacao ocorre por compartilhamento de eletrons?", "DIFICIL", "Ionica", "Covalente", "Metalica", "Dipolo induzido", "B");
            inserirPerguntaPadrao(pstmt, "Qual numero quantico indica o subnivel?", "DIFICIL", "Principal", "Magnetico", "Spin", "Azimutal", "D");
            inserirPerguntaPadrao(pstmt, "Em uma reacao de neutralizacao, acido + base forma principalmente:", "DIFICIL", "Sal e agua", "Oxido e gas", "Metal e agua", "Apenas sal", "A");
            inserirPerguntaPadrao(pstmt, "Qual geometria molecular do metano CH4?", "DIFICIL", "Linear", "Trigonal plana", "Tetraedrica", "Angular", "C");
            inserirPerguntaPadrao(pstmt, "Qual e a unidade usual de concentracao molar?", "DIFICIL", "mol/L", "g/s", "kg/m", "L/mol", "A");
        }
    }

    private static void inserirPerguntaPadrao(PreparedStatement pstmt, String enunciado, String dificuldade,
            String a, String b, String c, String d, String correta) throws SQLException {
        pstmt.setString(1, enunciado);
        pstmt.setString(2, dificuldade);
        pstmt.setString(3, a);
        pstmt.setString(4, b);
        pstmt.setString(5, c);
        pstmt.setString(6, d);
        pstmt.setString(7, correta);
        pstmt.executeUpdate();
    }
    private static void migrarTabelaUsuariosSeNecessario(Connection conn) throws SQLException {
        Set<String> colunas = new HashSet<>();

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("PRAGMA table_info(usuarios)")) {
            while (rs.next()) {
                colunas.add(rs.getString("name"));
            }
        }

        if (colunas.isEmpty() || (colunas.contains("usuario") && colunas.contains("email"))) {
            return;
        }

        try (Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE usuarios_novo (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "usuario VARCHAR(50) NOT NULL UNIQUE," +
                    "email VARCHAR(100) NOT NULL UNIQUE," +
                    "senha VARCHAR(255) NOT NULL," +
                    "apelido VARCHAR(50)," +
                    "pontos INT DEFAULT 0," +
                    "quizzes_feitos INT DEFAULT 0," +
                    "sequencia INT DEFAULT 0," +
                    "nivel INTEGER DEFAULT 1)");

            if (colunas.contains("login")) {
                stmt.execute("INSERT OR IGNORE INTO usuarios_novo (id, usuario, email, senha, apelido) " +
                        "SELECT id, " +
                        "login, " +
                        "CASE WHEN instr(login, '@') > 0 THEN login ELSE login || '@etec.local' END, " +
                        "senha, " +
                        (colunas.contains("apelido") ? "apelido " : "NULL ") +
                        "FROM usuarios");
            }

            stmt.execute("DROP TABLE usuarios");
            stmt.execute("ALTER TABLE usuarios_novo RENAME TO usuarios");
        }
    }

    private static void garantirColuna(Statement stmt, String nome, String tipo) {
        try {
            stmt.execute("ALTER TABLE usuarios ADD COLUMN " + nome + " " + tipo);
        } catch (SQLException e) {
            // A coluna provavelmente já existe.
        }
    }

    public static boolean cadastrarUsuario(String usuario, String email, String senha) {
        String sql = "INSERT INTO usuarios(usuario, email, senha) VALUES (?, ?, ?)";
        ultimoErro = "";

        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, usuario);
            pstmt.setString(2, email);
            pstmt.setString(3, senha);
            pstmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            ultimoErro = e.getMessage();
            System.out.println("Erro ao salvar: " + e.getMessage());
            return false;
        }
    }

    public static boolean salvarPergunta(
            String enunciado,
            String dificuldade,
            String alternativaA,
            String alternativaB,
            String alternativaC,
            String alternativaD,
            String alternativaCorreta,
            String nomeImagem,
            byte[] imagem) {

        String sql = "INSERT INTO perguntas (" +
                "enunciado, dificuldade, alternativa_a, alternativa_b, alternativa_c, alternativa_d, " +
                "alternativa_correta, nome_imagem, imagem) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        ultimoErro = "";

        try (Connection conn = DriverManager.getConnection(SERVER_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE DATABASE IF NOT EXISTS quimicando CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
        } catch (SQLException e) {
            ultimoErro = e.getMessage();
            System.out.println("Erro ao criar banco MySQL: " + e.getMessage());
            return false;
        }

        try (Connection conn = conectar(); Statement stmt = conn.createStatement()) {
            criarTabelaPerguntas(stmt);
            popularPerguntasIniciais(conn);

            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, enunciado);
                pstmt.setString(2, dificuldade);
                pstmt.setString(3, alternativaA);
                pstmt.setString(4, alternativaB);
                pstmt.setString(5, alternativaC);
                pstmt.setString(6, alternativaD);
                pstmt.setString(7, alternativaCorreta);
                pstmt.setString(8, nomeImagem);

                if (imagem == null || imagem.length == 0) {
                    pstmt.setNull(9, Types.BLOB);
                } else {
                    pstmt.setBytes(9, imagem);
                }

                pstmt.executeUpdate();
                return true;
            }
        } catch (SQLException e) {
            ultimoErro = e.getMessage();
            System.out.println("Erro ao salvar pergunta: " + e.getMessage());
            return false;
        }
    }

    public static boolean validarLogin(String email, String senha) {
        String sql = "SELECT * FROM usuarios WHERE email = ? AND senha = ?";
        ultimoErro = "";

        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            pstmt.setString(2, senha);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            ultimoErro = e.getMessage();
            System.out.println("Erro no login: " + e.getMessage());
            return false;
        }
    } // FIX 3: chave de fechamento de validarLogin que estava faltando

    public static void atualizarApelido(String email, String novoApelido) {
        String sql = "UPDATE usuarios SET apelido = ? WHERE email = ?";

        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, novoApelido);
            pstmt.setString(2, email);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar apelido: " + e.getMessage());
        }
    }

    public static String buscarApelido(String email) {
        String sql = "SELECT apelido FROM usuarios WHERE email = ?";

        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getString("apelido");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar apelido: " + e.getMessage());
        }

        return "";
    }

    public static ProgressoUsuario buscarProgresso(String email) {
        ProgressoUsuario progresso = new ProgressoUsuario();
        progresso.nivel = 1;
        progresso.conquistas = "Primeiro Acesso";

        if (email == null || email.trim().isEmpty()) {
            return progresso;
        }

        String sql = "SELECT pontos, quizzes_feitos, sequencia, nivel FROM usuarios WHERE email = ?";

        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                progresso.pontos = rs.getInt("pontos");
                progresso.quizzesFeitos = rs.getInt("quizzes_feitos");
                progresso.sequencia = rs.getInt("sequencia");
                progresso.nivel = Math.max(1, rs.getInt("nivel"));
                progresso.ranking = buscarRanking(conn, email);
                progresso.conquistas = montarConquistas(progresso);
            }

        } catch (SQLException e) {
            ultimoErro = e.getMessage();
            System.out.println("Erro ao buscar progresso: " + e.getMessage());
        }

        return progresso;
    }

    public static void registrarResultadoQuiz(String email, int pontosGanhos, boolean acertouSequencia) {
        if (email == null || email.trim().isEmpty()) {
            return;
        }

        String sql = "UPDATE usuarios SET " +
                "pontos = pontos + ?, " +
                "quizzes_feitos = quizzes_feitos + 1, " +
                "sequencia = CASE WHEN ? THEN sequencia + 1 ELSE 0 END, " +
                "nivel = ((pontos + ?) / 100) + 1 " +
                "WHERE email = ?";

        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            int pontos = Math.max(0, pontosGanhos);
            pstmt.setInt(1, pontos);
            pstmt.setBoolean(2, acertouSequencia);
            pstmt.setInt(3, pontos);
            pstmt.setString(4, email);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            ultimoErro = e.getMessage();
            System.out.println("Erro ao registrar resultado: " + e.getMessage());
        }
    }

    private static int buscarRanking(Connection conn, String email) throws SQLException {
        String sql = "SELECT COUNT(*) + 1 AS posicao FROM usuarios " +
                "WHERE pontos > (SELECT pontos FROM usuarios WHERE email = ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("posicao");
            }
        }

        return 0;
    }

    private static String montarConquistas(ProgressoUsuario progresso) {
        StringBuilder conquistas = new StringBuilder("Primeiro Acesso");

        if (progresso.quizzesFeitos >= 1) {
            conquistas.append("\nPrimeiro Quiz");
        }
        if (progresso.pontos >= 50) {
            conquistas.append("\nAprendiz de Química");
        }
        if (progresso.pontos >= 100) {
            conquistas.append("\nNível 2 Alcançado");
        }
        if (progresso.sequencia >= 3) {
            conquistas.append("\nSequência de 3");
        }
        if (progresso.quizzesFeitos >= 5) {
            conquistas.append("\nEstudante Dedicado");
        }

        return conquistas.toString();
    }
}
