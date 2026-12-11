package src.view.widgets;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

public class Imagem extends JPanel {
        private final BufferedImage imagem;

        public Imagem(BufferedImage imagem) {
            this.imagem = imagem;
            setOpaque(false);
            setPreferredSize(new Dimension(400, 300));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (imagem == null) return;

            double escala = Math.min(
                (double) getWidth() / imagem.getWidth(),
                (double) getHeight() / imagem.getHeight()
            );
            int w = (int) (imagem.getWidth() * escala);
            int h = (int) (imagem.getHeight() * escala);
            int x = (getWidth() - w) / 2;
            int y = (getHeight() - h) / 2;

            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                                RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2.drawImage(imagem, x, y, w, h, this);
        }
    }