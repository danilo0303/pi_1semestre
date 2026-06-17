package com.mycompany.projeto_integrador;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import org.netbeans.lib.awtextra.AbsoluteConstraints;
import org.netbeans.lib.awtextra.AbsoluteLayout;

public final class TelaUtils {
    private static final Dimension TELA = Toolkit.getDefaultToolkit().getScreenSize();
    public static final int LARGURA = TELA.width;
    public static final int ALTURA = TELA.height;

    private TelaUtils() {
    }

    public static void configurarTela(JFrame tela) {
        Dimension tamanhoTela = new Dimension(LARGURA, ALTURA);

        if (tela.isDisplayable()) {
            tela.dispose();
        }

        tela.setUndecorated(true);
        tela.setResizable(false);
        tela.getContentPane().setPreferredSize(tamanhoTela);
        tela.getContentPane().setMinimumSize(tamanhoTela);
        tela.getContentPane().setSize(tamanhoTela);
        tela.setPreferredSize(tamanhoTela);
        tela.setMinimumSize(tamanhoTela);
        tela.setBounds(0, 0, LARGURA, ALTURA);

        tela.pack();
        aplicarTelaCheia(tela);
        tela.getContentPane().revalidate();
        tela.getContentPane().repaint();

        tela.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                aplicarTelaCheia(tela);
                tela.getContentPane().revalidate();
                tela.getContentPane().repaint();
            }
        });
    }

    private static void aplicarTelaCheia(JFrame tela) {
        tela.setLocation(0, 0);
        tela.setBounds(0, 0, LARGURA, ALTURA);
        tela.setExtendedState(tela.getExtendedState() | JFrame.MAXIMIZED_BOTH);
    }

    public static void escalarComponentes(Container container, int larguraBase, int alturaBase) {
        double escalaX = (double) LARGURA / larguraBase;
        double escalaY = (double) ALTURA / alturaBase;

        for (Component componente : container.getComponents()) {
            int x = componente.getX();
            int y = componente.getY();
            int largura = componente.getWidth();
            int altura = componente.getHeight();

            int novoX = (int) Math.round(x * escalaX);
            int novoY = (int) Math.round(y * escalaY);
            int novaLargura = (int) Math.round(largura * escalaX);
            int novaAltura = (int) Math.round(altura * escalaY);

            definirBounds(componente, novoX, novoY, Math.max(1, novaLargura), Math.max(1, novaAltura));

            if (componente instanceof Container) {
                escalarComponentes((Container) componente, larguraBase, alturaBase);
            }
        }
    }

    public static int escalarX(int valor, int larguraBase) {
        return (int) Math.round(valor * ((double) LARGURA / larguraBase));
    }

    public static int escalarY(int valor, int alturaBase) {
        return (int) Math.round(valor * ((double) ALTURA / alturaBase));
    }

    public static void configurarFundo(JLabel label, String recurso) {
        URL url = TelaUtils.class.getResource(recurso);
        if (url != null) {
            Image imagem = new ImageIcon(url).getImage();
            Image redimensionada = imagem.getScaledInstance(LARGURA, ALTURA, Image.SCALE_SMOOTH);
            label.setIcon(new ImageIcon(redimensionada));
        }

        label.setText("");
        definirBounds(label, 0, 0, LARGURA, ALTURA);
    }

    public static void configurarImagem(JLabel label, String recurso) {
        URL url = TelaUtils.class.getResource(recurso);
        if (url != null) {
            int largura = Math.max(1, label.getWidth());
            int altura = Math.max(1, label.getHeight());
            Image imagem = new ImageIcon(url).getImage();
            Image redimensionada = imagem.getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
            label.setIcon(new ImageIcon(redimensionada));
        }

        label.setText("");
    }

    private static void definirBounds(Component componente, int x, int y, int largura, int altura) {
        componente.setBounds(x, y, largura, altura);

        Container parent = componente.getParent();
        if (parent != null && parent.getLayout() instanceof AbsoluteLayout) {
            ((AbsoluteLayout) parent.getLayout()).addLayoutComponent(
                    componente,
                    new AbsoluteConstraints(x, y, largura, altura)
            );
        }
    }
}
