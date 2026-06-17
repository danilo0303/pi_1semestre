package com.mycompany.projeto_integrador;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.HashMap;
import java.util.Map;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public final class UtilResolucao {

    private static final class BoundsOriginais {
        final int x;
        final int y;
        final int largura;
        final int altura;

        BoundsOriginais(Component componente) {
            Rectangle r = componente.getBounds();
            x = r.x;
            y = r.y;
            largura = Math.max(r.width, 1);
            altura = Math.max(r.height, 1);
        }
    }

    private UtilResolucao() {
    }

    public static void ajustarTelaResponsiva(JFrame frame, JLabel fundo) {
        Container content = frame.getContentPane();
        content.setLayout(null);
        content.validate();

        Map<Component, BoundsOriginais> originais = new HashMap<>();
        for (Component componente : content.getComponents()) {
            if (componente != fundo) {
                originais.put(componente, new BoundsOriginais(componente));
            }
        }

        Rectangle fundoOriginal = fundo != null ? fundo.getBounds() : new Rectangle(0, 0, 1600, 900);
        int origemX = fundoOriginal.x;
        int origemY = fundoOriginal.y;
        int larguraDesign = Math.max(fundoOriginal.width, 1);
        int alturaDesign = Math.max(fundoOriginal.height, 1);

        Image imagemFundo = null;
        if (fundo != null && fundo.getIcon() instanceof ImageIcon) {
            imagemFundo = ((ImageIcon) fundo.getIcon()).getImage();
        }
        Image imagemFundoFinal = imagemFundo;

        Runnable aplicarEscala = () -> {
            Dimension area = obterAreaUtil(content);
            int largura = area.width;
            int altura = area.height;
            if (largura <= 0 || altura <= 0) {
                return;
            }

            double escalaX = (double) largura / larguraDesign;
            double escalaY = (double) altura / alturaDesign;

            for (Map.Entry<Component, BoundsOriginais> entry : originais.entrySet()) {
                BoundsOriginais b = entry.getValue();
                entry.getKey().setBounds(
                        (int) Math.round((b.x - origemX) * escalaX),
                        (int) Math.round((b.y - origemY) * escalaY),
                        Math.max(1, (int) Math.round(b.largura * escalaX)),
                        Math.max(1, (int) Math.round(b.altura * escalaY))
                );
            }

            if (fundo != null) {
                fundo.setBounds(0, 0, largura, altura);
                if (imagemFundoFinal != null) {
                    fundo.setIcon(new ImageIcon(
                            imagemFundoFinal.getScaledInstance(largura, altura, Image.SCALE_SMOOTH)
                    ));
                }
                content.setComponentZOrder(fundo, content.getComponentCount() - 1);
            }

            content.revalidate();
            content.repaint();
        };

        frame.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                aplicarEscala.run();
            }
        });

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                aplicarEscala.run();
            }
        });

        SwingUtilities.invokeLater(aplicarEscala);
    }

    private static Dimension obterAreaUtil(Container content) {
        int largura = content.getWidth();
        int altura = content.getHeight();

        if (largura <= 0 || altura <= 0) {
            return Toolkit.getDefaultToolkit().getScreenSize();
        }

        return new Dimension(largura, altura);
    }
}
