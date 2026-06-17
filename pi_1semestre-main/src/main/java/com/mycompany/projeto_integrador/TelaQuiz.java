package com.mycompany.projeto_integrador;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComponent;
import javax.swing.JOptionPane;

public class TelaQuiz extends javax.swing.JFrame {

    private static class Pergunta {
        String enunciado, a, b, c, d, correta;

        Pergunta(String enunciado, String a, String b, String c, String d, String correta) {
            this.enunciado = enunciado;
            this.a = a;
            this.b = b;
            this.c = c;
            this.d = d;
            this.correta = correta;
        }
    }

    private static class CircularProgress extends JComponent {
        private int progress;

        void setProgress(int progress) {
            this.progress = Math.max(0, Math.min(100, progress));
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int size = Math.min(getWidth(), getHeight()) - 18;
            int x = (getWidth() - size) / 2;
            int y = (getHeight() - size) / 2;
            g2.setStroke(new BasicStroke(12, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.setColor(new Color(220, 220, 220, 160));
            g2.drawOval(x, y, size, size);
            g2.setColor(new Color(56, 152, 73));
            g2.drawArc(x, y, size, size, 90, -Math.round(progress * 3.6f));
            g2.dispose();
        }
    }

    private final List<Pergunta> listaPerguntas = new ArrayList<>();
    private int indiceAtual = 0;
    private int acertos = 0;
    private int erros = 0;
    private String dificuldadeEscolhida;
    private CircularProgress graficoProgresso;

    public TelaQuiz(String dificuldade) {
        initComponents();
        this.dificuldadeEscolhida = dificuldade;
        configurarTela();
        carregarPerguntasDoBanco();
        exibirPergunta();
    }

    public TelaQuiz() {
        this("FACIL");
    }

    private void configurarTela() {
        TelaUtils.escalarComponentes(getContentPane(), 902, 601);
        TelaUtils.configurarImagem(jLabel2, "/Captura de tela 2026-06-01 095439.png");
        TelaUtils.configurarImagem(jLabel3, "/Captura de tela 2026-06-01 095439.png");
        jLabel4.setText("");
        TelaUtils.configurarFundo(jLabel1, "/ultimo_quiz.jpg");

        graficoProgresso = new CircularProgress();
        graficoProgresso.setBounds(
                TelaUtils.escalarX(695, 902),
                TelaUtils.escalarY(135, 601),
                TelaUtils.escalarX(145, 902),
                TelaUtils.escalarY(145, 601));
        getContentPane().add(graficoProgresso);
        getContentPane().setComponentZOrder(graficoProgresso, 0);
        graficoProgresso.setProgress(0);

        lblProgressoTexto.setText("0");
        lblAcertos.setText("0");
        lblErros.setText("0");

        java.awt.Font fonteQuiz = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17).deriveFont(17.5f);
        lblEnunciado.setFont(fonteQuiz);
        rbAlternativaA.setFont(fonteQuiz);
        rbAlternativaB.setFont(fonteQuiz);
        rbAlternativaC.setFont(fonteQuiz);
        rbAlternativaD.setFont(fonteQuiz);

        TelaUtils.configurarTela(this);
    }

    private void exibirPergunta() {
        if (listaPerguntas.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Nenhuma pergunta encontrada para esta dificuldade. Cadastre perguntas na tela do professor.");
            new Dificuldade().setVisible(true);
            dispose();
            return;
        }

        if (indiceAtual < listaPerguntas.size()) {
            Pergunta p = listaPerguntas.get(indiceAtual);
            lblEnunciado.setText("<html><body style='width: 720px; text-align:center;'>" + p.enunciado + "</body></html>");
            rbAlternativaA.setText(p.a);
            rbAlternativaB.setText(p.b);
            rbAlternativaC.setText(p.c);
            rbAlternativaD.setText(p.d);
            buttonGroup1.clearSelection();

            int numeroPergunta = indiceAtual + 1;
            lblProgressoTexto.setText(String.valueOf(numeroPergunta));
            int progressoPorcentagem = Math.round((indiceAtual * 100f) / listaPerguntas.size());
            graficoProgresso.setProgress(progressoPorcentagem);
        } else {
            lblProgressoTexto.setText(String.valueOf(listaPerguntas.size()));
            graficoProgresso.setProgress(100);
            Conexao.registrarResultadoQuiz(Conexao.usuarioLogado, acertos * 10, erros == 0);
            JOptionPane.showMessageDialog(this,
                    "Quiz concluido! Voce acertou " + acertos + " de " + listaPerguntas.size() + ".");
            new TelaFinalQuiz().setVisible(true);
            dispose();
        }
    }

    private void carregarPerguntasDoBanco() {
        Conexao.inicializarBanco();
        String sql = "SELECT enunciado, alternativa_a, alternativa_b, alternativa_c, alternativa_d, "
                + "alternativa_correta FROM perguntas WHERE dificuldade = ? ORDER BY id LIMIT 10";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, dificuldadeEscolhida);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    listaPerguntas.add(new Pergunta(
                            rs.getString("enunciado"),
                            rs.getString("alternativa_a"),
                            rs.getString("alternativa_b"),
                            rs.getString("alternativa_c"),
                            rs.getString("alternativa_d"),
                            rs.getString("alternativa_correta")));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar perguntas: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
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

        btnProxima.setFont(new java.awt.Font("Sitka Text", 0, 18)); // NOI18N
        btnProxima.setForeground(new java.awt.Color(255, 255, 255));
        btnProxima.setText("");
        btnProxima.setToolTipText("");
        btnProxima.setBorderPainted(false);
        btnProxima.setContentAreaFilled(false);
        btnProxima.setFocusPainted(false);
        btnProxima.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnProxima.addActionListener(this::btnProximaActionPerformed);
        getContentPane().add(btnProxima, new org.netbeans.lib.awtextra.AbsoluteConstraints(336, 472, 185, 51));

        lblEnunciado.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17).deriveFont(17.5f)); // NOI18N
        lblEnunciado.setText("jLabel2");
        getContentPane().add(lblEnunciado, new org.netbeans.lib.awtextra.AbsoluteConstraints(205, 115, 420, 58));

        buttonGroup1.add(rbAlternativaA);
        rbAlternativaA.setText("jRadioButton1");
        rbAlternativaA.setOpaque(false);
        rbAlternativaA.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17).deriveFont(17.5f));
        rbAlternativaA.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        getContentPane().add(rbAlternativaA, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 176, 410, 52));

        buttonGroup1.add(rbAlternativaB);
        rbAlternativaB.setText("jRadioButton1");
        rbAlternativaB.setOpaque(false);
        rbAlternativaB.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17).deriveFont(17.5f));
        rbAlternativaB.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        getContentPane().add(rbAlternativaB, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 244, 410, 52));

        buttonGroup1.add(rbAlternativaC);
        rbAlternativaC.setText("jRadioButton1");
        rbAlternativaC.setOpaque(false);
        rbAlternativaC.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17).deriveFont(17.5f));
        rbAlternativaC.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        getContentPane().add(rbAlternativaC, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 313, 410, 52));

        buttonGroup1.add(rbAlternativaD);
        rbAlternativaD.setText("jRadioButton1");
        rbAlternativaD.setOpaque(false);
        rbAlternativaD.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17).deriveFont(17.5f));
        rbAlternativaD.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        getContentPane().add(rbAlternativaD, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 380, 410, 52));

        lblProgressoTexto.setFont(new java.awt.Font("Segoe UI", 1, 60)); // NOI18N
        lblProgressoTexto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblProgressoTexto.setText("0");
        lblProgressoTexto.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        getContentPane().add(lblProgressoTexto, new org.netbeans.lib.awtextra.AbsoluteConstraints(718, 137, 100, 100));

        lblAcertos.setFont(new java.awt.Font("SWIsop1", 0, 36)); // NOI18N
        lblAcertos.setForeground(new java.awt.Color(0, 153, 0));
        lblAcertos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAcertos.setText("0");
        getContentPane().add(lblAcertos, new org.netbeans.lib.awtextra.AbsoluteConstraints(696, 300, 58, 52));

        lblErros.setFont(new java.awt.Font("SWIsop1", 0, 36)); // NOI18N
        lblErros.setForeground(new java.awt.Color(153, 0, 51));
        lblErros.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblErros.setText("0");
        getContentPane().add(lblErros, new org.netbeans.lib.awtextra.AbsoluteConstraints(784, 300, 58, 52));

        lblTexto.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17).deriveFont(17.5f)); // NOI18N
        lblTexto.setForeground(new java.awt.Color(51, 153, 0));
        lblTexto.setText("Acertos");
        getContentPane().add(lblTexto, new org.netbeans.lib.awtextra.AbsoluteConstraints(688, 280, 70, 20));

        jLabel5.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17).deriveFont(17.5f)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(153, 0, 51));
        jLabel5.setText("Erros");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(786, 280, 60, 20));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Captura de tela 2026-06-01 095439.png"))); // NOI18N
        jLabel2.setText(" ");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 305, 40, 30));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Captura de tela 2026-06-01 095439.png"))); // NOI18N
        jLabel3.setText("jLabel3");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(795, 305, 40, 30));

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
        if (listaPerguntas.isEmpty()) {
            return;
        }

        if (buttonGroup1.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "Por favor, selecione uma alternativa antes de continuar!");
            return;
        }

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

        Pergunta p = listaPerguntas.get(indiceAtual);
        if (opcaoEscolhida.equalsIgnoreCase(p.correta)) {
            acertos++;
            lblAcertos.setText(String.valueOf(acertos));
        } else {
            erros++;
            lblErros.setText(String.valueOf(erros));
        }

        indiceAtual++;
        exibirPergunta();
    }//GEN-LAST:event_btnProximaActionPerformed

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
