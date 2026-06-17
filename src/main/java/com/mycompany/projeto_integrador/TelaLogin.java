/*
xx' * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package com.mycompany.projeto_integrador;

import javax.swing.JOptionPane;

public class TelaLogin extends javax.swing.JFrame {

    private boolean senhaVisivel = false;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaLogin.class.getName());

    public TelaLogin() {
        initComponents();
        txtsenha.setText("");
        txtsenha.setEchoChar('*');
        jTextArea2.setText("");
        jLabel2.setVisible(false);
        jLabel4.setText("");
        setLocationRelativeTo(null);
        setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        UtilResolucao.ajustarTelaResponsiva(this, jLabel4);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnlogar = new javax.swing.JButton();
        btnOlho = new javax.swing.JButton();
        lblEmail = new javax.swing.JLabel();
        lblSenha = new javax.swing.JLabel();
        txtlogin = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        txtsenha = new javax.swing.JPasswordField();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnregistrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setAutoRequestFocus(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnlogar.setText("");
        btnlogar.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        btnlogar.setBorderPainted(false);
        btnlogar.setContentAreaFilled(false);
        btnlogar.setFocusPainted(false);
        btnlogar.setOpaque(false);
        btnlogar.addActionListener(this::btnlogarActionPerformed);
        getContentPane().add(btnlogar, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 470, 280, 50));

        btnOlho.setText("");
        btnOlho.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        btnOlho.setBorderPainted(false);
        btnOlho.setContentAreaFilled(false);
        btnOlho.setFocusPainted(false);
        btnOlho.addActionListener(this::btnOlhoActionPerformed);
        getContentPane().add(btnOlho, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 399, 34, 32));

        lblEmail.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblEmail.setText("e-mail");
        getContentPane().add(lblEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 325, 160, 22));

        lblSenha.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblSenha.setText("senha");
        getContentPane().add(lblSenha, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 376, 160, 22));

        jTextArea2.setColumns(20);
        jTextArea2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        jTextArea2.setMargin(new java.awt.Insets(3, 42, 0, 0));
        jTextArea2.setOpaque(false);
        jTextArea2.setRows(1);
        txtlogin.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        txtlogin.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        txtlogin.setBorder(null);
        txtlogin.setOpaque(false);
        txtlogin.getViewport().setOpaque(false);
        txtlogin.setViewportView(jTextArea2);

        getContentPane().add(txtlogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 350, 240, 30));

        txtsenha.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        txtsenha.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        txtsenha.setMargin(new java.awt.Insets(0, 0, 0, 0));
        txtsenha.setBorder(null);
        txtsenha.setOpaque(false);
        txtsenha.setText("");
        txtsenha.addActionListener(this::txtsenhaActionPerformed);
        getContentPane().add(txtsenha, new org.netbeans.lib.awtextra.AbsoluteConstraints(444, 400, 155, 30));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/592e7107-7100-4b61-82e7-df407124.png"))); // NOI18N
        jLabel4.setText("");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 10, 1110, 700));

        jLabel2.setText("");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 380, -1, -1));

        btnregistrar.setText("");
        btnregistrar.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        btnregistrar.setBorderPainted(false);
        btnregistrar.setContentAreaFilled(false);
        btnregistrar.setFocusPainted(false);
        btnregistrar.setOpaque(false);
        btnregistrar.addActionListener(this::btnregistrarActionPerformed);
        getContentPane().add(btnregistrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 560, 280, 40));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnlogarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlogarActionPerformed
        String login = jTextArea2.getText().trim().replaceAll("\\s+", "");
        String senha = new String(txtsenha.getPassword()).trim();

        if (login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Preencha e-mail/usuário e senha!");
            return;
        }

        boolean usuarioExiste = Conexao.validarLogin(login, senha);

        if (usuarioExiste) {
            if ("professor".equalsIgnoreCase(Conexao.tipoUsuarioLogado)) {
                JOptionPane.showMessageDialog(null, "Login de professor realizado!");
                Telainicio_professor tela = new Telainicio_professor();
                tela.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(null, "Login de aluno realizado!");
                TelaInicio tela = new TelaInicio();
                tela.setVisible(true);
            }
            dispose();
        } else {
        javax.swing.JOptionPane.showMessageDialog(null, "Usuário não encontrado!\nFaça o cadastro.");
        TelaRegistrar tela = new TelaRegistrar();
        tela.setVisible(true);
            dispose();
        }
    }//GEN-LAST:event_btnlogarActionPerformed

    private void btnregistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregistrarActionPerformed
        TelaRegistrar tela = new TelaRegistrar();
        tela.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnregistrarActionPerformed

    private void btnOlhoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOlhoActionPerformed
        if (senhaVisivel) {
            txtsenha.setEchoChar('*');
            senhaVisivel = false;
        } else {
            txtsenha.setEchoChar((char) 0);
            senhaVisivel = true;
        }
    }//GEN-LAST:event_btnOlhoActionPerformed

    private void txtsenhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsenhaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtsenhaActionPerformed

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

        java.awt.EventQueue.invokeLater(() -> new TelaLogin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnOlho;
    private javax.swing.JButton btnlogar;
    private javax.swing.JButton btnregistrar;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblSenha;
    private javax.swing.JTextArea jTextArea2;
    private javax.swing.JScrollPane txtlogin;
    private javax.swing.JPasswordField txtsenha;
    // End of variables declaration//GEN-END:variables
}
