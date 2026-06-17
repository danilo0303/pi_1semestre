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
        Conexao.inicializarBanco();
        jLabel2.setText("");
        jLabel2.setVisible(false);
        txtsenha.setEchoChar('*');
        TelaUtils.escalarComponentes(getContentPane(), 1110, 700);
        TelaUtils.configurarFundo(jLabel4, "/592e7107-7100-4b61-82e7-df407124.png");
        TelaUtils.configurarTela(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnlogar = new java.awt.Button();
        btnOlho = new javax.swing.JButton();
        txtlogin = new javax.swing.JTextField();
        txtsenha = new javax.swing.JPasswordField();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnregistrar = new java.awt.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setAutoRequestFocus(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnlogar.setLabel("Entrar");
        btnlogar.addActionListener(this::btnlogarActionPerformed);
        getContentPane().add(btnlogar, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 470, 280, 50));

        btnOlho.setText("Ver");
        btnOlho.setBorderPainted(false);
        btnOlho.setContentAreaFilled(false);
        btnOlho.setFocusPainted(false);
        btnOlho.addActionListener(this::btnOlhoActionPerformed);
        getContentPane().add(btnOlho, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 400, 30, 30));
        getContentPane().add(txtlogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 350, 240, 30));
        getContentPane().add(txtsenha, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 400, 200, 30));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/592e7107-7100-4b61-82e7-df407124.png"))); // NOI18N
        jLabel4.setText("");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(-60, -120, 1920, 1080));

        jLabel2.setText("");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 380, -1, -1));

        btnregistrar.setLabel("Registrar");
        btnregistrar.addActionListener(this::btnregistrarActionPerformed);
        getContentPane().add(btnregistrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 560, 280, 40));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnlogarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlogarActionPerformed
        String email = txtlogin.getText().trim();
        String senha = new String(txtsenha.getPassword());

        boolean usuarioExiste = Conexao.validarLogin(email, senha);

        if (usuarioExiste) {
            Conexao.usuarioLogado = email;
            JOptionPane.showMessageDialog(null, "Login realizado!");
            Dificuldade tela = new Dificuldade();
            tela.setVisible(true);
            dispose();
        } else if (Conexao.getUltimoErro() != null && !Conexao.getUltimoErro().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                "NÃ£o foi possÃ­vel fazer login.\nDetalhe: " + Conexao.getUltimoErro());
        } else {
            JOptionPane.showMessageDialog(null,
                "UsuÃ¡rio nÃ£o encontrado!\nFaÃ§a o cadastro.");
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
    private java.awt.Button btnlogar;
    private java.awt.Button btnregistrar;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField txtlogin;
    private javax.swing.JPasswordField txtsenha;
    // End of variables declaration//GEN-END:variables
}
