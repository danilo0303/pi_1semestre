/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.projeto_integrador;

import javax.swing.JOptionPane;

public class TelaRegistrar extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaRegistrar.class.getName());

    public TelaRegistrar() {
        initComponents();
        jLabel2.setText("");
        setLocationRelativeTo(null);
        setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        UtilResolucao.ajustarTelaResponsiva(this, jLabel2);
        // Limpar placeholders dos campos
        txtusuario.setText("");
        txtemail.setText("");
        txtsenha.setText("");
        txtconfirmarsenha.setText("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtemail = new javax.swing.JTextField();
        txtusuario = new javax.swing.JTextField();
        btncriarconta = new javax.swing.JButton();
        txtsenha = new javax.swing.JTextField();
        txtconfirmarsenha = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtemail.setText("");
        txtemail.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        txtemail.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtemail.setBorder(null);
        txtemail.setOpaque(false);
        txtemail.addActionListener(this::txtemailActionPerformed);
        getContentPane().add(txtemail, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 386, 230, 28));

        txtusuario.setText("");
        txtusuario.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        txtusuario.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtusuario.setBorder(null);
        txtusuario.setOpaque(false);
        getContentPane().add(txtusuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 338, 230, 28));

        btncriarconta.setText("");
        btncriarconta.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        btncriarconta.setBorderPainted(false);
        btncriarconta.setContentAreaFilled(false);
        btncriarconta.setFocusPainted(false);
        btncriarconta.setOpaque(false);
        btncriarconta.addActionListener(this::btncriarcontaActionPerformed);
        getContentPane().add(btncriarconta, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 510, 270, 30));

        txtsenha.setText("");
        txtsenha.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        txtsenha.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtsenha.setBorder(null);
        txtsenha.setOpaque(false);
        txtsenha.addActionListener(this::txtsenhaActionPerformed);
        getContentPane().add(txtsenha, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 426, 210, 28));

        txtconfirmarsenha.setText("");
        txtconfirmarsenha.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 18));
        txtconfirmarsenha.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtconfirmarsenha.setBorder(null);
        txtconfirmarsenha.setOpaque(false);
        txtconfirmarsenha.addActionListener(this::txtconfirmarsenhaActionPerformed);
        getContentPane().add(txtconfirmarsenha, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 466, 210, 28));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/roca7a95c9f0-a1c7-4c76-b67f-7fa4.png"))); // NOI18N
        jLabel2.setText("");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 70, 1056, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtconfirmarsenhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtconfirmarsenhaActionPerformed
        // não utilizado
    }//GEN-LAST:event_txtconfirmarsenhaActionPerformed

    private void btncriarcontaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncriarcontaActionPerformed
        String usuario = txtusuario.getText().trim();
        String email = txtemail.getText().trim();
        String senha = txtsenha.getText();
        String confirmar = txtconfirmarsenha.getText();

        if (usuario.isEmpty() || email.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Preencha todos os campos!");
            return;
        }

        if (!senha.equals(confirmar)) {
            JOptionPane.showMessageDialog(null, "As senhas não coincidem!");
            return;
        }

        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(null, "Informe um e-mail válido para fazer login depois.");
            return;
        }

        boolean salvo = Conexao.cadastrarUsuario(usuario, email, senha.trim(), "aluno");
        if (salvo) {
            JOptionPane.showMessageDialog(null, "Conta criada com sucesso!\nFaça login com seu e-mail e senha.");
            TelaLogin tela = new TelaLogin();
            tela.setVisible(true);
            dispose();
        } else if (Conexao.emailOuUsuarioJaExiste(usuario, email)) {
            JOptionPane.showMessageDialog(null, "Este e-mail ou nome de usuário já está cadastrado.");
        } else {
            JOptionPane.showMessageDialog(null, "Não foi possível salvar a conta.\nVerifique se o MySQL está rodando e veja a aba Output do NetBeans.");
        }
    }//GEN-LAST:event_btncriarcontaActionPerformed

    private void txtemailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtemailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtemailActionPerformed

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

        java.awt.EventQueue.invokeLater(() -> new TelaRegistrar().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btncriarconta;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField txtconfirmarsenha;
    private javax.swing.JTextField txtemail;
    private javax.swing.JTextField txtsenha;
    private javax.swing.JTextField txtusuario;
    // End of variables declaration//GEN-END:variables
}
