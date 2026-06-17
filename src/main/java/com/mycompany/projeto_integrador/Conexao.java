package com.mycompany.projeto_integrador;

import java.sql.*;

public class Conexao {
    private static final String SERVER_URL = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&useUnicode=true&characterEncoding=UTF-8";
    private static final String URL = "jdbc:mysql://localhost:3306/quimicando?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&useUnicode=true&characterEncoding=UTF-8";  
    private static final String USER = "root";
    private static final String PASSWORD = "Mphddhpm7!";
    public static String usuarioLogado;
    public static String tipoUsuarioLogado = "aluno";

    public static Connection conectar() throws SQLException {
         return DriverManager.getConnection(
            URL,
            USER,
            PASSWORD
    );
    }

    public static void inicializarBanco() {
        String sqlUsuarios = "CREATE TABLE IF NOT EXISTS usuarios (" +
                     "id INT AUTO_INCREMENT PRIMARY KEY," +
                     "usuario VARCHAR(50) NOT NULL UNIQUE," +
                     "email VARCHAR(100) NOT NULL UNIQUE," +
                     "senha VARCHAR(255) NOT NULL," +
                     "apelido VARCHAR(50)," +
                     "tipo VARCHAR(20) DEFAULT 'aluno'," +
                     "Pontos INT DEFAULT 0," +
                     "quiz_feitos INT DEFAULT 0," +
                     "sequencia_dias INT DEFAULT 0)";

        String sqlPerguntas = "CREATE TABLE IF NOT EXISTS perguntas (" +
                      "id INT AUTO_INCREMENT PRIMARY KEY," +
                      "pergunta TEXT NOT NULL," +
                      "opcao_a VARCHAR(255) NOT NULL," +
                      "opcao_b VARCHAR(255) NOT NULL," +
                      "opcao_c VARCHAR(255) NOT NULL," +
                      "opcao_d VARCHAR(255) NOT NULL," +
                      "resposta_correta CHAR(1) NOT NULL," +
                      "dificuldade VARCHAR(20) NOT NULL," +
                      "imagem LONGBLOB)";

        try (Connection conn = DriverManager.getConnection(SERVER_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE DATABASE IF NOT EXISTS quimicando CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci");
        } catch (SQLException e) {
            System.out.println("Erro ao criar banco MySQL: " + e.getMessage());
            return;
        }

        try (Connection conn = conectar(); Statement stmt = conn.createStatement()) {
            stmt.execute(sqlUsuarios);
            stmt.execute(sqlPerguntas);

            // Garantir que colunas novas existam em tabelas já criadas anteriormente
            try { stmt.execute("ALTER TABLE usuarios ADD COLUMN tipo VARCHAR(20) DEFAULT 'aluno'"); } catch (SQLException ignored) {}
            try { stmt.execute("ALTER TABLE usuarios ADD COLUMN apelido VARCHAR(50)"); } catch (SQLException ignored) {}
            try { stmt.execute("ALTER TABLE usuarios ADD COLUMN Pontos INT DEFAULT 0"); } catch (SQLException ignored) {}
            try { stmt.execute("ALTER TABLE usuarios ADD COLUMN quiz_feitos INT DEFAULT 0"); } catch (SQLException ignored) {}
            try { stmt.execute("ALTER TABLE usuarios ADD COLUMN sequencia_dias INT DEFAULT 0"); } catch (SQLException ignored) {}

            // Criar conta de professor ETEC se não existir
            String check = "SELECT count(*) FROM usuarios WHERE email = 'admin@etec.com'";
            ResultSet rs = stmt.executeQuery(check);
            if (rs.next() && rs.getInt(1) == 0) {
                stmt.execute("INSERT INTO usuarios (usuario, email, senha, apelido, tipo) VALUES ('Administrador', 'admin@etec.com', 'etec2026adm', 'Administrador', 'professor')");
                System.out.println("Conta de professor ETEC criada com sucesso!");
            }
            stmt.execute("UPDATE usuarios SET tipo = 'professor' WHERE email = 'admin@etec.com'");

            String checkAluno = "SELECT count(*) FROM usuarios WHERE email = 'aluno@etec.com'";
            ResultSet rsAluno = stmt.executeQuery(checkAluno);
            if (rsAluno.next() && rsAluno.getInt(1) == 0) {
                stmt.execute("INSERT INTO usuarios (usuario, email, senha, apelido, tipo) VALUES ('aluno_teste', 'aluno@etec.com', 'aluno123', 'Aluno Teste', 'aluno')");
                System.out.println("Conta de aluno teste criada com sucesso!");
            }

            popularPerguntasPadraoSeVazio(conn);
        } catch (SQLException e) {
            System.out.println("Erro ao inicializar MySQL: " + e.getMessage());
        }
    }

    private static void popularPerguntasPadraoSeVazio(Connection conn) throws SQLException {
        try (Statement check = conn.createStatement();
             ResultSet rs = check.executeQuery("SELECT COUNT(*) FROM perguntas")) {
            if (!rs.next() || rs.getInt(1) > 0) {
                return;
            }
        }

        String sql = "INSERT INTO perguntas (pergunta, opcao_a, opcao_b, opcao_c, opcao_d, resposta_correta, dificuldade) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String[][] perguntas = {
            {"Qual é o símbolo químico da água?", "H2O", "CO2", "NaCl", "O2", "A", "Fácil"},
            {"Qual gás nós respiramos para sobreviver?", "Nitrogênio", "Oxigênio", "Hélio", "Dióxido de Carbono", "B", "Fácil"},
            {"O que representa o símbolo \"O\" na tabela periódica?", "Ouro", "Osmio", "Oxigênio", "Ozônio", "C", "Fácil"},
            {"Qual é o estado físico do gelo?", "Líquido", "Gasoso", "Sólido", "Plasmático", "C", "Fácil"},
            {"O sal de cozinha é composto principalmente por qual substância?", "Cloreto de Sódio", "Bicarbonato de Sódio", "Sulfato de Magnésio", "Carbonato de Cálcio", "A", "Fácil"},
            {"Qual é o símbolo químico do elemento Carbono?", "Ca", "C", "Car", "Co", "B", "Fácil"},
            {"Qual destas opções é uma mistura homogênea?", "Água e óleo", "Água e sal dissolvido", "Areia e água", "Salada de frutas", "B", "Fácil"},
            {"Qual é o elemento mais abundante no universo?", "Oxigênio", "Hélio", "Hidrogênio", "Carbono", "C", "Fácil"},
            {"Qual partícula do átomo possui carga elétrica positiva?", "Elétron", "Próton", "Nêutron", "Fóton", "B", "Fácil"},
            {"O que acontece com a água durante a evaporação?", "Passa do sólido para o líquido", "Passa do líquido para o gasoso", "Passa do gasoso para o líquido", "Passa do líquido para o sólido", "B", "Fácil"},
            {"Qual é o símbolo químico do Ouro?", "Or", "Au", "Ou", "Ag", "B", "Fácil"},
            {"Qual é o principal gás responsável pelo efeito estufa?", "Oxigênio", "Dióxido de Carbono", "Nitrogênio", "Hélio", "B", "Fácil"},
            {"Qual ferramenta de laboratório é usada para medir volumes de líquidos?", "Proveta", "Tubo de ensaio", "Bico de Bunsen", "Pinça", "A", "Fácil"},
            {"O que são átomos que ganham ou perdem elétrons?", "Moléculas", "Íons", "Isótopos", "Quarks", "B", "Fácil"},
            {"Qual é o pH de uma substância considerada neutra (como a água pura)?", "0", "5", "7", "14", "C", "Fácil"},
            {"Qual é o símbolo químico do Ferro?", "Fe", "Fr", "Fo", "Fi", "A", "Fácil"},
            {"Qual destas substâncias é considerada um ácido natural?", "Suco de limão", "Bicarbonato de sódio", "Água sanitária", "Sabonete", "A", "Fácil"},
            {"As colunas verticais da tabela periódica são chamadas de quê?", "Períodos", "Famílias ou Grupos", "Linhas", "Blocos", "B", "Fácil"},
            {"Qual elemento químico é essencial para a formação dos nossos ossos?", "Ferro", "Cálcio", "Potássio", "Sódio", "B", "Fácil"},
            {"Qual partícula atômica não possui carga elétrica?", "Próton", "Elétron", "Nêutron", "Pósitron", "C", "Fácil"},
            {"O que acontece na fusão da água?", "Gelo vira vapor", "Água líquida vira vapor", "Gelo vira água líquida", "Vapor vira gelo", "C", "Fácil"},
            {"Qual é o símbolo químico do Sódio?", "So", "Sd", "Na", "Nu", "C", "Fácil"},
            {"O que é o oxigênio líquido em termos de estados da matéria?", "Uma substância simples", "Uma mistura", "Um elemento isolado", "Um composto químico", "A", "Fácil"},
            {"Qual destas opções representa uma transformação química?", "Rasgar um papel", "Queimar uma folha de papel", "Derreter gelo", "Quebrar um copo de vidro", "B", "Fácil"},
            {"Qual o nome da menor parte de uma substância que mantém suas propriedades?", "Célula", "Mistura", "Molécula", "Átomo", "D", "Fácil"},
            {"Qual elemento possui o número atômico 11?", "Oxigênio", "Sódio", "Carbono", "Ferro", "B", "Difícil"},
            {"Qual o nome da ligação onde há compartilhamento de elétrons?", "Iônica", "Metálica", "Covalente", "Dipolo", "C", "Difícil"},
            {"Quem é considerado o pai da Tabela Periódica moderna?", "Dalton", "Mendeleev", "Rutherford", "Bohr", "B", "Difícil"},
            {"Qual dessas substâncias é um elemento transurânico?", "Urânio", "Plutônio", "Chumbo", "Mercúrio", "B", "Difícil"},
            {"O que afirma a Lei de Lavoisier sobre as reações químicas?", "A massa aumenta", "A energia se dissipa", "Na natureza nada se cria, tudo se transforma", "O volume é constante", "C", "Difícil"},
            {"Quantos elétrons o elemento Carbono possui em sua camada de valência?", "2", "4", "6", "8", "B", "Difícil"},
            {"Qual é a geometria molecular da molécula de água (H2O)?", "Linear", "Trigonal Plana", "Angular", "Tetraédrica", "C", "Difícil"},
            {"Qual o nome do processo de separação de misturas baseado na diferença de pontos de ebulição?", "Filtração", "Decantação", "Destilação", "Centrifugação", "C", "Difícil"},
            {"Qual dos seguintes gases é considerado um gás nobre?", "Hidrogênio", "Flúor", "Árgon", "Cloro", "C", "Difícil"},
            {"Qual o nome do fenômeno onde um mesmo elemento forma substâncias simples diferentes (ex: grafite e diamante)?", "Isomeria", "Alotropia", "Ressonância", "Isotopia", "B", "Difícil"},
            {"Uma solução com pH igual a 3 é classificada como:", "Altamente básica", "Levemente alcalina", "Ácida", "Neutra", "C", "Difícil"},
            {"Qual cientista propôs o modelo atômico conhecido como \"pudim de passas\"?", "Dalton", "Thomson", "Rutherford", "Bohr", "B", "Difícil"},
            {"O que indica o número de massa (A) de um átomo?", "Apenas os prótons", "Apenas os elétrons", "A soma de prótons e nêutrons", "A soma de prótons e elétrons", "C", "Difícil"},
            {"Qual tipo de radiação possui o maior poder de penetração na matéria?", "Alfa (α)", "Beta (β)", "Gama (γ)", "Raios-X", "C", "Difícil"},
            {"Qual o nome da propriedade que mede a tendência de um átomo de atrair elétrons em uma ligação?", "Eletropositividade", "Raio atômico", "Eletronegatividade", "Afinidade eletrônica", "C", "Difícil"},
            {"Qual o número de Avogadro, que representa 1 mol de entidades?", "6,02 x 10^23", "3,14 x 10^23", "9,81 x 10^23", "1,66 x 10^-24", "A", "Difícil"},
            {"O que caracteriza uma reação termoquímica exotérmica?", "Absorção de calor", "Liberação de calor", "Ganho de elétrons", "Diminuição da pressão", "B", "Difícil"},
            {"Qual é a fórmula molecular do ácido sulfúrico?", "HCl", "HNO3", "H2SO4", "H3PO4", "C", "Difícil"},
            {"Em uma cuba eletrolítica (eletrólise), o polo positivo é chamado de:", "Cátodo", "Ânodo", "Eletrodo neutro", "Ponte salina", "B", "Difícil"},
            {"Qual o nome da propriedade dos líquidos que gera resistência à sua expansão superficial?", "Viscosidade", "Densidade", "Tensão superficial", "Capilaridade", "C", "Difícil"},
            {"Qual é o único metal que se encontra em estado líquido em temperatura ambiente?", "Gálio", "Césio", "Frâncio", "Mercúrio", "D", "Difícil"},
            {"Átomos que possuem o mesmo número de nêutrons, mas números de prótons diferentes, são:", "Isótopos", "Isóbaros", "Isótonos", "Isômeros", "C", "Difícil"},
            {"Qual das seguintes forças intermoleculares é a mais forte?", "Dipolo-induzido", "Dipolo-dipolo", "Ligações de Hidrogênio", "Forças de London", "C", "Difícil"},
            {"O que acontece com o Nox (número de oxidação) de um elemento quando ele sofre uma redução?", "Aumenta", "Diminui", "Fica zerado", "Permanece constante", "B", "Difícil"},
            {"Qual é a hibridização do átomo de carbono que realiza apenas ligações simples?", "sp", "sp2", "sp3", "spd", "C", "Difícil"}
        };

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (String[] p : perguntas) {
                pstmt.setString(1, p[0]);
                pstmt.setString(2, p[1]);
                pstmt.setString(3, p[2]);
                pstmt.setString(4, p[3]);
                pstmt.setString(5, p[4]);
                pstmt.setString(6, p[5]);
                pstmt.setString(7, p[6]);
                pstmt.addBatch();
            }
            pstmt.executeBatch();
            System.out.println("Perguntas padrão inseridas no banco (" + perguntas.length + " questões).");
        }
    }
    public static boolean cadastrarUsuario(String usuario, String email, String senha) {
        return cadastrarUsuario(usuario, email, senha, "aluno");
    }

    public static boolean emailOuUsuarioJaExiste(String usuario, String email) {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE email = ? OR usuario = ?";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, email);
            pstmt.setString(2, usuario);
            ResultSet rs = pstmt.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao verificar usuário: " + e.getMessage());
            return false;
        }
    }

    public static boolean validarLogin(String login, String senha) {
        String sql = "SELECT email, tipo FROM usuarios WHERE (email = ? OR usuario = ?) AND senha = ?";

        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, login);
            pstmt.setString(2, login);
            pstmt.setString(3, senha);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                usuarioLogado = rs.getString("email");
                tipoUsuarioLogado = rs.getString("tipo");
                if (tipoUsuarioLogado == null || tipoUsuarioLogado.trim().isEmpty()) {
                    tipoUsuarioLogado = "aluno";
                }
                return true;
            }
            usuarioLogado = null;
            tipoUsuarioLogado = "aluno";
            return false;

        } catch (SQLException e) {
            System.out.println("Erro no login: " + e.getMessage());
            return false;
        }
    }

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
    
    public static ResultSet buscarPerguntaAleatoria(String nivelDificuldade) {
    // Seleciona uma pergunta aleatória que corresponda ao nível filtrado ('Fácil' ou 'Difícil')
    String sql = "SELECT * FROM perguntas WHERE dificuldade = ? ORDER BY RAND() LIMIT 1";
    
    try {
        // Estabelece a conexão e prepara a query
        Connection conn = conectar();
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, nivelDificuldade);
        
        // Retorna o resultado da busca para ser usado na tela do quiz
        return pstmt.executeQuery(); 
    } catch (SQLException e) {
        System.out.println("Erro ao filtrar pergunta no banco: " + e.getMessage());
        return null;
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

    public static String buscarTipoUsuario(String email) {
        String sql = "SELECT tipo FROM usuarios WHERE email = ?";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getString("tipo");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar tipo: " + e.getMessage());
        }
        return "aluno";
    }

    public static void salvarPontuacao(String email, int pontosGanhos, int quizFeitos) {
        String sql = "UPDATE usuarios SET Pontos = Pontos + ?, quiz_feitos = quiz_feitos + ? WHERE email = ?";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, pontosGanhos);
            pstmt.setInt(2, quizFeitos);
            pstmt.setString(3, email);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao salvar pontuacao: " + e.getMessage());
        }
    }

    public static int[] buscarDadosPerfil(String email) {
        String sql = "SELECT Pontos, quiz_feitos, sequencia_dias FROM usuarios WHERE email = ?";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new int[]{rs.getInt("Pontos"), rs.getInt("quiz_feitos"), rs.getInt("sequencia_dias")};
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar dados do perfil: " + e.getMessage());
        }
        return new int[]{0, 0, 0};
    }

    public static boolean cadastrarUsuario(String usuario, String email, String senha, String tipo) {
        inicializarBanco();

        if (emailOuUsuarioJaExiste(usuario, email)) {
            System.out.println("Cadastro recusado: e-mail ou usuário já existe.");
            return false;
        }

        String sql = "INSERT INTO usuarios(usuario, email, senha, tipo) VALUES (?, ?, ?, ?)";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, usuario);
            pstmt.setString(2, email);
            pstmt.setString(3, senha);
            pstmt.setString(4, tipo);
            pstmt.executeUpdate();
            System.out.println("Usuário cadastrado: " + email);
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao salvar usuário: " + e.getMessage());
            return false;
        }
    }

    public static void inserirPergunta(String pergunta, String dificuldade, String altA, String altB, String altC, String altD, String correta) {
        String sql = "INSERT INTO perguntas(pergunta, opcao_a, opcao_b, opcao_c, opcao_d, resposta_correta, dificuldade) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, pergunta);
            pstmt.setString(2, altA);
            pstmt.setString(3, altB);
            pstmt.setString(4, altC);
            pstmt.setString(5, altD);
            pstmt.setString(6, correta);
            pstmt.setString(7, dificuldade);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erro ao inserir pergunta: " + e.getMessage());
        }
    }
}
