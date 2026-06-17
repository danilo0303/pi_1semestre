package com.mycompany.projeto_integrador;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import javax.swing.text.PlainDocument;

public class TelaEsperaProfessor extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaEsperaProfessor.class.getName());
    private static final int LIMITE_ENUNCIADO = 200;

    private byte[] imagemAnexada;
    private String nomeImagemAnexada;

    public TelaEsperaProfessor() {
        Conexao.inicializarBanco();
        initComponents();
        TelaUtils.escalarComponentes(getContentPane(), 1920, 1080);
        configurarComponentes();
        configurarFundoPergunta();
        TelaUtils.configurarTela(this);
    }

    private void configurarComponentes() {
        ButtonGroup grupoDificuldade = new ButtonGroup();
        grupoDificuldade.add(rbFacil);
        grupoDificuldade.add(rbDificil);
        rbFacil.setSelected(true);

        ButtonGroup grupoCorreta = new ButtonGroup();
        grupoCorreta.add(rbCorretaA);
        grupoCorreta.add(rbCorretaB);
        grupoCorreta.add(rbCorretaC);
        grupoCorreta.add(rbCorretaD);
        rbCorretaA.setSelected(true);

        ((PlainDocument) txtEnunciado.getDocument()).setDocumentFilter(new LimiteTextoFilter(LIMITE_ENUNCIADO));
        txtEnunciado.getDocument().addDocumentListener((SimpleDocumentListener) e -> atualizarContador());

        deixarTransparente(txtEnunciado);
        deixarTransparente(txtAlternativaA);
        deixarTransparente(txtAlternativaB);
        deixarTransparente(txtAlternativaC);
        deixarTransparente(txtAlternativaD);
    }

    private void deixarTransparente(javax.swing.text.JTextComponent componente) {
        componente.setOpaque(false);
        componente.setBorder(null);
    }

    private void configurarFundoPergunta() {
        String recurso = "/WhatsApp Image 2026-06-04 at 18.28.19.jpeg";
        URL url = getClass().getResource(recurso);

        Image imagem = null;
        if (url != null) {
            imagem = new ImageIcon(url).getImage();
        } else {
            File arquivo = new File("src/main/java" + recurso);
            if (arquivo.exists()) {
                imagem = new ImageIcon(arquivo.getAbsolutePath()).getImage();
            }
        }

        if (imagem != null) {
            Image redimensionada = imagem.getScaledInstance(TelaUtils.LARGURA, TelaUtils.ALTURA, Image.SCALE_SMOOTH);
            jLabelFundo.setIcon(new ImageIcon(redimensionada));
        }

        jLabelFundo.setText("");
        jLabelFundo.setBounds(0, 0, TelaUtils.LARGURA, TelaUtils.ALTURA);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnVoltar = new javax.swing.JButton();
        scrollEnunciado = new javax.swing.JScrollPane();
        txtEnunciado = new javax.swing.JTextArea();
        lblContador = new javax.swing.JLabel();
        rbFacil = new javax.swing.JRadioButton();
        rbDificil = new javax.swing.JRadioButton();
        txtAlternativaA = new javax.swing.JTextField();
        txtAlternativaB = new javax.swing.JTextField();
        txtAlternativaC = new javax.swing.JTextField();
        txtAlternativaD = new javax.swing.JTextField();
        rbCorretaA = new javax.swing.JRadioButton();
        rbCorretaB = new javax.swing.JRadioButton();
        rbCorretaC = new javax.swing.JRadioButton();
        rbCorretaD = new javax.swing.JRadioButton();
        btnAnexar = new javax.swing.JButton();
        lblImagem = new javax.swing.JLabel();
        btnCancelar = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        jLabelFundo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Criar pergunta");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnVoltar.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        btnVoltar.setText("Voltar");
        btnVoltar.setBorderPainted(false);
        btnVoltar.setContentAreaFilled(false);
        btnVoltar.setFocusPainted(false);
        btnVoltar.addActionListener(this::btnVoltarActionPerformed);
        getContentPane().add(btnVoltar, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 195, 70));

        scrollEnunciado.setBorder(null);
        scrollEnunciado.setOpaque(false);

        txtEnunciado.setColumns(20);
        txtEnunciado.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        txtEnunciado.setLineWrap(true);
        txtEnunciado.setRows(5);
        txtEnunciado.setWrapStyleWord(true);
        scrollEnunciado.setViewportView(txtEnunciado);

        getContentPane().add(scrollEnunciado, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 240, 1168, 120));

        lblContador.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblContador.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblContador.setText("0/200");
        getContentPane().add(lblContador, new org.netbeans.lib.awtextra.AbsoluteConstraints(1450, 345, 110, 30));

        rbFacil.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        rbFacil.setForeground(new java.awt.Color(14, 140, 47));
        rbFacil.setText("FACIL");
        rbFacil.setFocusPainted(false);
        getContentPane().add(rbFacil, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 481, 190, 42));

        rbDificil.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        rbDificil.setForeground(new java.awt.Color(190, 30, 40));
        rbDificil.setText("DIFICIL");
        rbDificil.setFocusPainted(false);
        getContentPane().add(rbDificil, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 480, 210, 42));

        txtAlternativaA.setFont(new java.awt.Font("Segoe UI", 0, 21)); // NOI18N
        getContentPane().add(txtAlternativaA, new org.netbeans.lib.awtextra.AbsoluteConstraints(438, 606, 960, 46));

        txtAlternativaB.setFont(new java.awt.Font("Segoe UI", 0, 21)); // NOI18N
        getContentPane().add(txtAlternativaB, new org.netbeans.lib.awtextra.AbsoluteConstraints(438, 674, 960, 46));

        txtAlternativaC.setFont(new java.awt.Font("Segoe UI", 0, 21)); // NOI18N
        getContentPane().add(txtAlternativaC, new org.netbeans.lib.awtextra.AbsoluteConstraints(438, 744, 960, 46));

        txtAlternativaD.setFont(new java.awt.Font("Segoe UI", 0, 21)); // NOI18N
        getContentPane().add(txtAlternativaD, new org.netbeans.lib.awtextra.AbsoluteConstraints(438, 813, 960, 46));

        rbCorretaA.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        rbCorretaA.setText("Correta");
        rbCorretaA.setFocusPainted(false);
        getContentPane().add(rbCorretaA, new org.netbeans.lib.awtextra.AbsoluteConstraints(1445, 607, 160, 44));

        rbCorretaB.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        rbCorretaB.setText("Correta");
        rbCorretaB.setFocusPainted(false);
        getContentPane().add(rbCorretaB, new org.netbeans.lib.awtextra.AbsoluteConstraints(1445, 676, 160, 44));

        rbCorretaC.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        rbCorretaC.setText("Correta");
        rbCorretaC.setFocusPainted(false);
        getContentPane().add(rbCorretaC, new org.netbeans.lib.awtextra.AbsoluteConstraints(1445, 745, 160, 44));

        rbCorretaD.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        rbCorretaD.setText("Correta");
        rbCorretaD.setFocusPainted(false);
        getContentPane().add(rbCorretaD, new org.netbeans.lib.awtextra.AbsoluteConstraints(1445, 814, 160, 44));

        btnAnexar.setBackground(new java.awt.Color(116, 70, 180));
        btnAnexar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAnexar.setForeground(new java.awt.Color(255, 255, 255));
        btnAnexar.setText("Anexar imagem");
        btnAnexar.setFocusPainted(false);
        btnAnexar.addActionListener(this::btnAnexarActionPerformed);
        getContentPane().add(btnAnexar, new org.netbeans.lib.awtextra.AbsoluteConstraints(345, 920, 210, 58));

        lblImagem.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblImagem.setText("Nenhuma imagem anexada");
        getContentPane().add(lblImagem, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 920, 360, 58));

        btnCancelar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCancelar.setText("CANCELAR");
        btnCancelar.setFocusPainted(false);
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);
        getContentPane().add(btnCancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(1008, 920, 220, 58));

        btnSalvar.setBackground(new java.awt.Color(18, 94, 215));
        btnSalvar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnSalvar.setForeground(new java.awt.Color(255, 255, 255));
        btnSalvar.setText("SALVAR PERGUNTA");
        btnSalvar.setFocusPainted(false);
        btnSalvar.addActionListener(this::btnSalvarActionPerformed);
        getContentPane().add(btnSalvar, new org.netbeans.lib.awtextra.AbsoluteConstraints(1240, 920, 280, 58));

        jLabelFundo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/WhatsApp Image 2026-06-04 at 18.28.19.jpeg"))); // NOI18N
        jLabelFundo.setText("jLabelFundo");
        getContentPane().add(jLabelFundo, new org.netbeans.lib.awtextra.AbsoluteConstraints(-350, -10, 1920, 1080));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        TelaInicio tela = new TelaInicio();
        tela.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnVoltarActionPerformed

    private void btnAnexarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnexarActionPerformed
        anexarImagem();
    }//GEN-LAST:event_btnAnexarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        limparFormulario();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        salvarPergunta();
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void anexarImagem() {
        JFileChooser seletor = new JFileChooser();
        seletor.setDialogTitle("Anexar imagem da pergunta");
        seletor.setFileFilter(new FileNameExtensionFilter("Imagens", "png", "jpg", "jpeg"));

        if (seletor.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File arquivo = seletor.getSelectedFile();
        try {
            imagemAnexada = Files.readAllBytes(arquivo.toPath());
            nomeImagemAnexada = arquivo.getName();
            lblImagem.setText(nomeImagemAnexada);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Nao foi possivel anexar a imagem.");
        }
    }

    private void salvarPergunta() {
        String enunciado = txtEnunciado.getText().trim();
        String alternativaA = txtAlternativaA.getText().trim();
        String alternativaB = txtAlternativaB.getText().trim();
        String alternativaC = txtAlternativaC.getText().trim();
        String alternativaD = txtAlternativaD.getText().trim();

        if (enunciado.isEmpty() || alternativaA.isEmpty() || alternativaB.isEmpty()
                || alternativaC.isEmpty() || alternativaD.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha o enunciado e todas as alternativas.");
            return;
        }

        boolean salvou = Conexao.salvarPergunta(
                enunciado,
                rbFacil.isSelected() ? "FACIL" : "DIFICIL",
                alternativaA,
                alternativaB,
                alternativaC,
                alternativaD,
                alternativaCorretaSelecionada(),
                nomeImagemAnexada,
                imagemAnexada);

        if (salvou) {
            JOptionPane.showMessageDialog(this, "Pergunta salva com sucesso!");
            limparFormulario();
        } else {
            JOptionPane.showMessageDialog(this, "Nao foi possivel salvar.\nDetalhe: " + Conexao.getUltimoErro());
        }
    }

    private String alternativaCorretaSelecionada() {
        if (rbCorretaB.isSelected()) {
            return "B";
        }
        if (rbCorretaC.isSelected()) {
            return "C";
        }
        if (rbCorretaD.isSelected()) {
            return "D";
        }
        return "A";
    }

    private void limparFormulario() {
        txtEnunciado.setText("");
        txtAlternativaA.setText("");
        txtAlternativaB.setText("");
        txtAlternativaC.setText("");
        txtAlternativaD.setText("");
        rbFacil.setSelected(true);
        rbCorretaA.setSelected(true);
        imagemAnexada = null;
        nomeImagemAnexada = null;
        lblImagem.setText("Nenhuma imagem anexada");
        atualizarContador();
    }

    private void atualizarContador() {
        lblContador.setText(txtEnunciado.getText().length() + "/" + LIMITE_ENUNCIADO);
    }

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

        java.awt.EventQueue.invokeLater(() -> new TelaEsperaProfessor().setVisible(true));
    }

    private static class LimiteTextoFilter extends DocumentFilter {
        private final int limite;

        LimiteTextoFilter(int limite) {
            this.limite = limite;
        }

        @Override
        public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
            if (string != null && fb.getDocument().getLength() + string.length() <= limite) {
                super.insertString(fb, offset, string, attr);
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
            int tamanhoFinal = fb.getDocument().getLength() - length + (text == null ? 0 : text.length());
            if (tamanhoFinal <= limite) {
                super.replace(fb, offset, length, text, attrs);
            }
        }
    }

    @FunctionalInterface
    private interface SimpleDocumentListener extends javax.swing.event.DocumentListener {
        void update(javax.swing.event.DocumentEvent e);

        @Override
        default void insertUpdate(javax.swing.event.DocumentEvent e) {
            update(e);
        }

        @Override
        default void removeUpdate(javax.swing.event.DocumentEvent e) {
            update(e);
        }

        @Override
        default void changedUpdate(javax.swing.event.DocumentEvent e) {
            update(e);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnexar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel jLabelFundo;
    private javax.swing.JLabel lblContador;
    private javax.swing.JLabel lblImagem;
    private javax.swing.JRadioButton rbCorretaA;
    private javax.swing.JRadioButton rbCorretaB;
    private javax.swing.JRadioButton rbCorretaC;
    private javax.swing.JRadioButton rbCorretaD;
    private javax.swing.JRadioButton rbDificil;
    private javax.swing.JRadioButton rbFacil;
    private javax.swing.JScrollPane scrollEnunciado;
    private javax.swing.JTextField txtAlternativaA;
    private javax.swing.JTextField txtAlternativaB;
    private javax.swing.JTextField txtAlternativaC;
    private javax.swing.JTextField txtAlternativaD;
    private javax.swing.JTextArea txtEnunciado;
    // End of variables declaration//GEN-END:variables
}
