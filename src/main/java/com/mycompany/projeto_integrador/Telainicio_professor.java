/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.projeto_integrador;

public class Telainicio_professor extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Telainicio_professor.class.getName());

    public Telainicio_professor() {
        initComponents();
        jLabel1.setText("");
        configurarBotoesInvisiveis();
        setLocationRelativeTo(null);
        setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        UtilResolucao.ajustarTelaResponsiva(this, jLabel1);
    }

    private void configurarBotoesInvisiveis() {
        javax.swing.JButton[] botoes = {btnPerfil, btnJogar, btnCriarPergunta};

        for (javax.swing.JButton botao : botoes) {
            botao.setText("");
            botao.setBorderPainted(false);
            botao.setContentAreaFilled(false);
            botao.setFocusPainted(false);
            botao.setOpaque(false);
            botao.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnPerfil = new javax.swing.JButton();
        btnJogar = new javax.swing.JButton();
        btnCriarPergunta = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnPerfil.setText("perfil");
        btnPerfil.addActionListener(this::btnPerfilActionPerformed);
        getContentPane().add(btnPerfil, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 170, 80));

        btnJogar.setText("jogar botao");
        btnJogar.addActionListener(this::btnJogarActionPerformed);
        getContentPane().add(btnJogar, new org.netbeans.lib.awtextra.AbsoluteConstraints(535, 470, 500, 165));

        btnCriarPergunta.setText("criar a pergunta");
        btnCriarPergunta.addActionListener(this::btnCriarPerguntaActionPerformed);
        getContentPane().add(btnCriarPergunta, new org.netbeans.lib.awtextra.AbsoluteConstraints(535, 645, 500, 155));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/3552905f-d7fd-4f09-8886-17d1d676f6cc.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1537, 1023));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPerfilActionPerformed
        TelaPerfil tela = new TelaPerfil();
        tela.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnPerfilActionPerformed

    private void btnJogarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJogarActionPerformed
        Dificuldade tela = new Dificuldade();
        tela.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnJogarActionPerformed

    private void btnCriarPerguntaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCriarPerguntaActionPerformed
        TelaCriacao tela = new TelaCriacao();
        tela.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnCriarPerguntaActionPerformed

    public static void main(String args[]) {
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

        java.awt.EventQueue.invokeLater(() -> new Telainicio_professor().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCriarPergunta;
    private javax.swing.JButton btnJogar;
    private javax.swing.JButton btnPerfil;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
