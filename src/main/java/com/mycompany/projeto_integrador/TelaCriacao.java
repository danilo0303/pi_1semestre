/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.projeto_integrador;

/**
 *
 * @author Pedro H Toniolo
 */
public class TelaCriacao extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaCriacao.class.getName());
    private boolean tampasAlternativasCriadas = false;
    private String dificuldadeSelecionada = "Fácil";

    /**
     * Creates new form TelaCriacao
     */
    public TelaCriacao() {
        initComponents();
        configurarAparencia();
        jLabel1.setText("");
        setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        UtilResolucao.ajustarTelaResponsiva(this, jLabel1);

        // Botão Voltar (jButton5)
        jButton5.addActionListener(e -> {
            Telainicio_professor tela = new Telainicio_professor();
            tela.setVisible(true);
            dispose();
        });

        // Botão Salvar Pergunta (jButton3)
        jButton3.addActionListener(e -> {
            String enunciado = jTextPane1.getText().trim();
            String altA = jTextArea1.getText().trim();
            String altB = jTextArea2.getText().trim();
            String altC = jTextPane2.getText().trim();
            String altD = jTextArea3.getText().trim();

            if (enunciado.isEmpty() || altA.isEmpty() || altB.isEmpty() || altC.isEmpty() || altD.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
                return;
            }

            // Determinar qual alternativa é a correta pelos RadioButtons
            String correta = "";
            if (jRadioButton1.isSelected()) correta = "A";
            else if (jRadioButton2.isSelected()) correta = "B";
            else if (jRadioButton3.isSelected()) correta = "C";
            else if (jRadioButton4.isSelected()) correta = "D";
            else {
                javax.swing.JOptionPane.showMessageDialog(this, "Selecione a alternativa correta!");
                return;
            }

            Conexao.inserirPergunta(enunciado, dificuldadeSelecionada, altA, altB, altC, altD, correta);
            javax.swing.JOptionPane.showMessageDialog(this, "Pergunta criada com sucesso!");

            Telainicio_professor tela = new Telainicio_professor();
            tela.setVisible(true);
            dispose();
        });

        jButton1.setText("Fácil");
        jButton2.setText("Difícil");
        jButton3.setText("Salvar");
        jButton4.setText("Limpar");
        jButton5.setText("Voltar");

        // Botões de dificuldade
        jButton1.addActionListener(e -> { dificuldadeSelecionada = "Fácil"; jButton1.setEnabled(false); jButton2.setEnabled(true); });
        jButton2.addActionListener(e -> { dificuldadeSelecionada = "Difícil"; jButton2.setEnabled(false); jButton1.setEnabled(true); });

        // Botão Limpar (jButton4)
        jButton4.addActionListener(e -> {
            jTextPane1.setText("");
            jTextArea1.setText("");
            jTextArea2.setText("");
            jTextPane2.setText("");
            jTextArea3.setText("");
        });

        // Agrupar RadioButtons
        javax.swing.ButtonGroup bgCorreta = new javax.swing.ButtonGroup();
        bgCorreta.add(jRadioButton1);
        bgCorreta.add(jRadioButton2);
        bgCorreta.add(jRadioButton3);
        bgCorreta.add(jRadioButton4);
        jRadioButton1.setText("A");
        jRadioButton2.setText("B");
        jRadioButton3.setText("C");
        jRadioButton4.setText("D");
        configurarAparencia();
    }

    private void configurarAparencia() {
        cobrirCirculosDaImagem();

        javax.swing.JButton[] botoes = {jButton1, jButton2, jButton3, jButton4, jButton5};
        for (javax.swing.JButton botao : botoes) {
            botao.setText("");
            botao.setBorderPainted(false);
            botao.setContentAreaFilled(false);
            botao.setFocusPainted(false);
            botao.setOpaque(false);
            botao.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }

        java.awt.Font fonteCampo = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24);
        java.awt.Font fonteEnunciado = new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22);
        jTextPane1.setFont(fonteEnunciado);
        jTextArea1.setFont(fonteCampo);
        jTextArea2.setFont(fonteCampo);
        jTextPane2.setFont(fonteCampo);
        jTextArea3.setFont(fonteCampo);

        javax.swing.Icon normal = new CirculoAlternativaIcon(false);
        javax.swing.Icon selecionado = new CirculoAlternativaIcon(true);
        javax.swing.JRadioButton[] radios = {jRadioButton1, jRadioButton2, jRadioButton3, jRadioButton4};
        for (javax.swing.JRadioButton radio : radios) {
            radio.setText("Correta");
            radio.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
            radio.setIcon(normal);
            radio.setSelectedIcon(selecionado);
            radio.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
            radio.setIconTextGap(14);
            radio.setBorder(null);
            radio.setMargin(new java.awt.Insets(0, 0, 0, 0));
            radio.setOpaque(false);
            radio.setContentAreaFilled(false);
            radio.setFocusPainted(false);
            getContentPane().setComponentZOrder(radio, 0);
        }
    }

    private void cobrirCirculosDaImagem() {
        if (tampasAlternativasCriadas) {
            return;
        }

        java.awt.Color corFundo = new java.awt.Color(250, 248, 244);
        int[][] posicoes = {
            {1148, 580},
            {1148, 645},
            {1148, 705},
            {1148, 765}
        };

        for (int[] posicao : posicoes) {
            javax.swing.JLabel tampa = new javax.swing.JLabel();
            tampa.setOpaque(true);
            tampa.setBackground(corFundo);
            getContentPane().add(tampa, new org.netbeans.lib.awtextra.AbsoluteConstraints(posicao[0], posicao[1], 185, 58));
            getContentPane().setComponentZOrder(tampa, 1);
        }

        tampasAlternativasCriadas = true;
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

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jRadioButton3 = new javax.swing.JRadioButton();
        jRadioButton4 = new javax.swing.JRadioButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextPane1 = new javax.swing.JTextPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTextPane2 = new javax.swing.JTextPane();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTextArea3 = new javax.swing.JTextArea();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setText("jButton1");
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 450, 210, 60));

        jButton2.setText("jButton2");
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(515, 453, 220, 50));

        jRadioButton1.setText("jRadioButton1");
        jRadioButton1.addActionListener(this::jRadioButton1ActionPerformed);
        getContentPane().add(jRadioButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1158, 590, 150, 30));

        jRadioButton2.setText("jRadioButton2");
        jRadioButton2.addActionListener(this::jRadioButton2ActionPerformed);
        getContentPane().add(jRadioButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1160, 660, 150, 30));

        jRadioButton3.setText("jRadioButton3");
        getContentPane().add(jRadioButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1160, 720, 150, 30));

        jRadioButton4.setText("jRadioButton4");
        getContentPane().add(jRadioButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1160, 781, 150, 30));

        jScrollPane1.setViewportView(jTextPane1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(274, 220, 1010, 150));

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(344, 576, 790, 60));

        jTextArea2.setColumns(20);
        jTextArea2.setRows(5);
        jScrollPane3.setViewportView(jTextArea2);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(354, 650, 770, 50));

        jScrollPane4.setViewportView(jTextPane2);

        getContentPane().add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 710, 780, 50));

        jTextArea3.setColumns(20);
        jTextArea3.setRows(5);
        jScrollPane5.setViewportView(jTextArea3);

        getContentPane().add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 770, 780, 50));

        jButton3.setText("jButton3");
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 880, 230, 50));

        jButton4.setText("jButton4");
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 880, 170, 50));

        jButton5.setText("jButton5");
        getContentPane().add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, 160, 60));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/botoes1.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 6, 1534, 1030));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jRadioButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioButton2ActionPerformed

    private void jRadioButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new TelaCriacao().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JRadioButton jRadioButton3;
    private javax.swing.JRadioButton jRadioButton4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextArea jTextArea2;
    private javax.swing.JTextArea jTextArea3;
    private javax.swing.JTextPane jTextPane1;
    private javax.swing.JTextPane jTextPane2;
    // End of variables declaration//GEN-END:variables
}
