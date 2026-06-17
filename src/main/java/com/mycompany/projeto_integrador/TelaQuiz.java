package com.mycompany.projeto_integrador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;


public class TelaQuiz extends javax.swing.JFrame {

    // Classe interna auxiliar para organizar as perguntas na memória
    class Pergunta {
        String enunciado, a, b, c, d, correta;
        Pergunta(String enun, String a, String b, String c, String d, String corr) {
            this.enunciado = enun; 
            this.a = a; 
            this.b = b; 
            this.c = c; 
            this.d = d; 
            this.correta = corr;
        }
    }

    // Variáveis globais do jogo unificadas
    private List<Pergunta> listaPerguntas = new ArrayList<>();
    private int indiceAtual = 0;
    private int acertos = 0;
    private int erros = 0; 
    private String dificuldadeEscolhida;
    private circular graficoProgresso; // Seu gráfico circular customizado

    // CONSTRUTOR PRINCIPAL: Recebe a dificuldade escolhida pelo usuário
    public TelaQuiz(String dificuldade) {
        initComponents();
        configurarRadioButtons();
        jLabel1.setText("");
        jLabel2.setText("");
        jLabel3.setText("");
        jLabel4.setText("");
        setLocationRelativeTo(null);
        setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        this.dificuldadeEscolhida = normalizarDificuldade(dificuldade);
        
        // Inicializa e posiciona o gráfico circular (AbsoluteLayout exige constraints)
        graficoProgresso = new circular();
        getContentPane().add(graficoProgresso, new org.netbeans.lib.awtextra.AbsoluteConstraints(695, 135, 145, 145));
        getContentPane().setComponentZOrder(graficoProgresso, 0);
        graficoProgresso.setProgress(0);
        UtilResolucao.ajustarTelaResponsiva(this, jLabel1);

        // Define os textos dos placares com 0 no início do jogo
        lblProgressoTexto.setText("0");
        lblAcertos.setText("0");
        lblErros.setText("0");

        // Carrega o banco e inicia o fluxo de exibição
        carregarPerguntasDoBanco();
        if (listaPerguntas.isEmpty()) {
            return;
        }
        exibirPergunta();
    }

    // Construtor padrão vazio (exigido pelo editor do NetBeans)
    public TelaQuiz() {
        initComponents();
        configurarRadioButtons();
        jLabel1.setText("");
        jLabel2.setText("");
        jLabel3.setText("");
        jLabel4.setText("");
        setLocationRelativeTo(null);
        setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        UtilResolucao.ajustarTelaResponsiva(this, jLabel1);
    }
    
    // Método responsável por atualizar a interface gráfica com os dados da pergunta
    private void exibirPergunta() {
        // Verifica se ainda existem perguntas não respondidas na lista
        if (indiceAtual < listaPerguntas.size()) {
            Pergunta p = listaPerguntas.get(indiceAtual);
            
            // Injeta as informações vindas do MySQL nos componentes da tela
            lblEnunciado.setText("<html><body style='width: 455px;'>" + p.enunciado + "</body></html>");
            rbAlternativaA.setText(p.a);
            rbAlternativaB.setText(p.b);
            rbAlternativaC.setText(p.c);
            rbAlternativaD.setText(p.d);
            
            // Desmarca qualquer alternativa que tenha ficado selecionada da questão anterior
            buttonGroup1.clearSelection();
            
            // Atualiza o círculo principal com o número exato da questão (Começa em 0)
            lblProgressoTexto.setText(String.valueOf(indiceAtual + 1)); 
            
            // Mantém a atualização em background do componente circular gráfico
            int progressoPorcentagem = listaPerguntas.isEmpty() ? 0 : (indiceAtual * 100) / listaPerguntas.size();
            graficoProgresso.setProgress(progressoPorcentagem);
            
        } else {
            // Quando chega ao fim da lista, crava o número 10 e fecha o jogo
            lblProgressoTexto.setText("10"); 
            graficoProgresso.setProgress(100);
            
            // Salvar pontuação no banco
            if (Conexao.usuarioLogado != null) {
                Conexao.salvarPontuacao(Conexao.usuarioLogado, acertos * 10, 1);
            }
            
            JOptionPane.showMessageDialog(this, "Quiz Concluído! Você acertou " + acertos + " de " + listaPerguntas.size());
            
            // Redireciona o usuário para a Tela Final carregando os dados obtidos
            TelaFinalQuiz telaFinal = new TelaFinalQuiz(acertos, listaPerguntas.size());
            telaFinal.setVisible(true);
            this.dispose();
        }
    }
    
    // Método de conexão e captura de dados do MySQL
    private void carregarPerguntasDoBanco() {
        String sql = "SELECT * FROM perguntas WHERE dificuldade = ?";
        System.out.println("[DEBUG] carregarPerguntasDoBanco - dificuldade: '" + dificuldadeEscolhida + "'");

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            System.out.println("[DEBUG] Conexao OK, executando query...");
            stmt.setString(1, dificuldadeEscolhida);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                listaPerguntas.add(new Pergunta(
                    rs.getString("pergunta"),
                    rs.getString("opcao_a"),
                    rs.getString("opcao_b"),
                    rs.getString("opcao_c"),
                    rs.getString("opcao_d"),
                    rs.getString("resposta_correta")
                ));
            }

            System.out.println("[DEBUG] Perguntas carregadas: " + listaPerguntas.size());

            if (listaPerguntas.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhuma pergunta encontrada para esta dificuldade.");
                dispose();
            } else if (listaPerguntas.size() > 10) {
                listaPerguntas = new ArrayList<>(listaPerguntas.subList(0, 10));
            }

        } catch (Exception e) {
            System.out.println("[ERRO] Erro ao carregar perguntas: " + e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao conectar ao banco: " + e.getMessage());
        }
    } 

    private String normalizarDificuldade(String dificuldade) {
        if (dificuldade == null) {
            return "Fácil";
        }

        String valor = dificuldade.trim();
        if ("FACIL".equalsIgnoreCase(valor) || "F??cil".equalsIgnoreCase(valor)) {
            return "Fácil";
        }
        if ("DIFICIL".equalsIgnoreCase(valor) || "Dif??cil".equalsIgnoreCase(valor)) {
            return "Difícil";
        }
        return valor;
    }

    private void configurarRadioButtons() {
        javax.swing.Icon normal = new CirculoAlternativaIcon(false);
        javax.swing.Icon selecionado = new CirculoAlternativaIcon(true);
        javax.swing.JRadioButton[] alternativas = {
            rbAlternativaA, rbAlternativaB, rbAlternativaC, rbAlternativaD
        };

        for (javax.swing.JRadioButton alternativa : alternativas) {
            alternativa.setIcon(normal);
            alternativa.setSelectedIcon(selecionado);
            alternativa.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
            alternativa.setIconTextGap(14);
            alternativa.setBorder(null);
            alternativa.setMargin(new java.awt.Insets(0, 24, 0, 0));
        }
    }

    private static class CirculoAlternativaIcon implements javax.swing.Icon {
        private static final int SIZE = 44;
        private final boolean selecionado;

        CirculoAlternativaIcon(boolean selecionado) {
            this.selecionado = selecionado;
        }

        @Override
        public int getIconWidth() {
            return SIZE;
        }

        @Override
        public int getIconHeight() {
            return SIZE;
        }

        @Override
        public void paintIcon(java.awt.Component c, java.awt.Graphics g, int x, int y) {
            java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();
            g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new java.awt.Color(30, 30, 30));
            g2.setStroke(new java.awt.BasicStroke(2.5f));
            g2.drawOval(x + 2, y + 2, SIZE - 5, SIZE - 5);

            if (selecionado) {
                g2.setColor(new java.awt.Color(35, 95, 185));
                g2.fillOval(x + 14, y + 14, SIZE - 28, SIZE - 28);
            }

            g2.dispose();
        }
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        btnProxima = new javax.swing.JButton();
        lblEnunciado = new javax.swing.JLabel();
        rbAlternativaA = new javax.swing.JRadioButton();
        rbAlternativaB = new javax.swing.JRadioButton();
        rbAlternativaC = new javax.swing.JRadioButton();
        rbAlternativaD = new javax.swing.JRadioButton();
        lblProgressoTexto = new javax.swing.JLabel();
        lblAcertos = new javax.swing.JLabel();
        lblErros = new javax.swing.JLabel();
        lblTexto = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnProxima.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        btnProxima.setForeground(new java.awt.Color(255, 255, 255));
        btnProxima.setText("Próxima");
        btnProxima.setToolTipText("");
        btnProxima.setBorderPainted(false);
        btnProxima.setContentAreaFilled(false);
        btnProxima.setFocusPainted(false);
        btnProxima.addActionListener(this::btnProximaActionPerformed);
        getContentPane().add(btnProxima, new org.netbeans.lib.awtextra.AbsoluteConstraints(336, 472, 185, 51));

        lblEnunciado.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblEnunciado.setText("jLabel2");
        getContentPane().add(lblEnunciado, new org.netbeans.lib.awtextra.AbsoluteConstraints(205, 105, 440, 70));

        buttonGroup1.add(rbAlternativaA);
        rbAlternativaA.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        rbAlternativaA.setText("jRadioButton1");
        rbAlternativaA.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        rbAlternativaA.setIconTextGap(58);
        rbAlternativaA.setOpaque(false);
        rbAlternativaA.setContentAreaFilled(false);
        rbAlternativaA.setFocusPainted(false);
        getContentPane().add(rbAlternativaA, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 176, 450, 52));

        buttonGroup1.add(rbAlternativaB);
        rbAlternativaB.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        rbAlternativaB.setText("jRadioButton1");
        rbAlternativaB.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        rbAlternativaB.setIconTextGap(58);
        rbAlternativaB.setOpaque(false);
        rbAlternativaB.setContentAreaFilled(false);
        rbAlternativaB.setFocusPainted(false);
        getContentPane().add(rbAlternativaB, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 244, 450, 52));

        buttonGroup1.add(rbAlternativaC);
        rbAlternativaC.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        rbAlternativaC.setText("jRadioButton1");
        rbAlternativaC.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        rbAlternativaC.setIconTextGap(58);
        rbAlternativaC.setOpaque(false);
        rbAlternativaC.setContentAreaFilled(false);
        rbAlternativaC.setFocusPainted(false);
        getContentPane().add(rbAlternativaC, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 313, 450, 52));

        buttonGroup1.add(rbAlternativaD);
        rbAlternativaD.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        rbAlternativaD.setText("jRadioButton1");
        rbAlternativaD.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        rbAlternativaD.setIconTextGap(58);
        rbAlternativaD.setOpaque(false);
        rbAlternativaD.setContentAreaFilled(false);
        rbAlternativaD.setFocusPainted(false);
        getContentPane().add(rbAlternativaD, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 380, 450, 52));

        lblProgressoTexto.setFont(new java.awt.Font("Segoe UI", 1, 54)); // NOI18N
        lblProgressoTexto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblProgressoTexto.setText("0");
        lblProgressoTexto.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(lblProgressoTexto, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 128, 110, 110));

        lblAcertos.setFont(new java.awt.Font("Segoe UI", 1, 38)); // NOI18N
        lblAcertos.setForeground(new java.awt.Color(0, 153, 0));
        lblAcertos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAcertos.setText("0");
        getContentPane().add(lblAcertos, new org.netbeans.lib.awtextra.AbsoluteConstraints(715, 312, 50, 50));

        lblErros.setFont(new java.awt.Font("Segoe UI", 1, 38)); // NOI18N
        lblErros.setForeground(new java.awt.Color(153, 0, 51));
        lblErros.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblErros.setText("0");
        getContentPane().add(lblErros, new org.netbeans.lib.awtextra.AbsoluteConstraints(802, 312, 50, 50));

        lblTexto.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTexto.setForeground(new java.awt.Color(51, 153, 0));
        lblTexto.setText("Acertos");
        getContentPane().add(lblTexto, new org.netbeans.lib.awtextra.AbsoluteConstraints(696, 286, 75, 24));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(153, 0, 51));
        jLabel5.setText("Erros");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(796, 286, 60, 24));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Captura de tela 2026-06-01 095439.png"))); // NOI18N
        jLabel2.setText(" ");
        jLabel2.setVisible(false);
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(707, 337, 40, 22));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Captura de tela 2026-06-01 095439.png"))); // NOI18N
        jLabel3.setText("jLabel3");
        jLabel3.setVisible(false);
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(792, 337, 40, 22));

        jLabel4.setText("jLabel4");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(795, 305, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ultimo_quiz.jpg"))); // NOI18N
        jLabel1.setMaximumSize(new java.awt.Dimension(902, 601));
        jLabel1.setMinimumSize(new java.awt.Dimension(902, 601));
        jLabel1.setPreferredSize(new java.awt.Dimension(902, 601));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 902, 601));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnProximaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximaActionPerformed
        // 1. Obriga o usuário a escolher uma alternativa antes de avançar
        if (buttonGroup1.getSelection() == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, selecione uma alternativa antes de continuar!");
            return;
        }

        // 2. Captura a letra correspondente à opção que o usuário marcou
        String opcaoEscolhida = "";
        if (rbAlternativaA.isSelected()) {
            opcaoEscolhida = "A";
        } else if (rbAlternativaB.isSelected()) {
            opcaoEscolhida = "B";
        } else if (rbAlternativaC.isSelected()) {
            opcaoEscolhida = "C";
        } else if (rbAlternativaD.isSelected()) {
            opcaoEscolhida = "D";
        }

        // 3. Pega a pergunta atual da lista usando as suas variáveis
        Pergunta p = listaPerguntas.get(indiceAtual);

        // 4. SISTEMA DE PLACAR: Compara a escolha com a resposta correta
        if (opcaoEscolhida.equalsIgnoreCase(p.correta)) {
            acertos++; // Soma nos seus acertos
            lblAcertos.setText(String.valueOf(acertos)); // Atualiza o placar VERDE
        } else {
            erros++; // Soma nos seus erros
            lblErros.setText(String.valueOf(erros)); // Atualiza o placar VERMELHO
        }

        // 5. Avança para a próxima pergunta e recarrega a tela
        indiceAtual++;
        exibirPergunta();
    }      // TODO add your handling code here:
    //GEN-LAST:event_btnProximaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnProxima;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel lblAcertos;
    private javax.swing.JLabel lblEnunciado;
    private javax.swing.JLabel lblErros;
    private javax.swing.JLabel lblProgressoTexto;
    private javax.swing.JLabel lblTexto;
    private javax.swing.JRadioButton rbAlternativaA;
    private javax.swing.JRadioButton rbAlternativaB;
    private javax.swing.JRadioButton rbAlternativaC;
    private javax.swing.JRadioButton rbAlternativaD;
    // End of variables declaration//GEN-END:variables

}
