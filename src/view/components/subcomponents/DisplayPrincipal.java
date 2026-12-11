package src.view.components.subcomponents;

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JLayeredPane;
import src.view.widgets.Imagem;
import src.view.widgets.JPanelMod;

public class DisplayPrincipal extends JLayeredPane{
    private JPanelMod cdisplay = null;

    public DisplayPrincipal(double proporcao) {
        // Inicia a classe pai e configura um tamanho
        super(); 
        this.setPreferredSize(new Dimension((int)(449*proporcao), (int)(473*proporcao)));
        this.setMinimumSize(new Dimension((int)(449*proporcao), (int)(473*proporcao)));
        this.setMaximumSize(new Dimension((int)(449*proporcao), (int)(473*proporcao)));
        this.setOpaque(false);

        // Coloca o display
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/display.png"));
            Imagem display = new Imagem(imagem);
            display.setBounds(0, 0, (int)(449*proporcao), (int)(473*proporcao));
            this.add(display);
        } catch (IOException e) {}
    }

    public void setCDisplay(JPanelMod cdisplay) {
        // .setBounds(x, y, w, h); 
        // obrigatório do cdisplay

        this.add(cdisplay, JLayeredPane.PALETTE_LAYER);
        this.cdisplay = cdisplay;
        this.revalidate();
        this.repaint();
    }

    public void unsetDisplay() {
        if (this.cdisplay != null) {
            this.remove(this.cdisplay);
            this.cdisplay = null;
            this.revalidate();
            this.repaint();
        }
    }

    public void eventoEsquerda() {
        this.cdisplay.eventoEsquerda();
    }

    public void eventoDireita() {
        this.cdisplay.eventoDireita();
    }

    public void eventoCima() {
        this.cdisplay.eventoCima();
    }

    public void eventoBaixo() {
        this.cdisplay.eventoBaixo();
    }

    public void eventoOk() {
        this.cdisplay.eventoOk();
    }
}
