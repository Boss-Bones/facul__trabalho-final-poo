package src.view.components;

import src.view.widgets.Imagem;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

public class LinhaDebug extends JPanel {
    public LinhaDebug(double proporcao) {
        // Iniciando a classe pai e mais algumas configurações
        super(); 
        this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS)); 
        this.setPreferredSize(new Dimension((int)(694*proporcao), (int)(117*proporcao)));
        this.setMinimumSize(new Dimension((int)(694*proporcao), (int)(117*proporcao)));
        this.setMaximumSize(new Dimension((int)(694*proporcao), (int)(177*proporcao)));
        this.setOpaque(false);

        // Coloca o switch
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/switch_debug.png"));
            Imagem switch_debug = new Imagem(imagem);
            switch_debug.setPreferredSize(new Dimension((int)(359*proporcao), (int)(177*proporcao)));
            switch_debug.setMinimumSize(new Dimension((int)(359*proporcao), (int)(177*proporcao)));
            switch_debug.setMaximumSize(new Dimension((int)(359*proporcao), (int)(177*proporcao)));
            this.add(switch_debug);
        } catch (IOException e) {}

        // Espaço para colocar cada um no seu canro
        this.add(Box.createHorizontalGlue());

        // Coloca o display
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/display_debug.png"));
            Imagem display_debug = new Imagem(imagem);
            display_debug.setPreferredSize(new Dimension((int)(180*proporcao), (int)(177*proporcao)));
            display_debug.setMinimumSize(new Dimension((int)(180*proporcao), (int)(177*proporcao)));
            display_debug.setMaximumSize(new Dimension((int)(180*proporcao), (int)(177*proporcao)));
            this.add(display_debug);
        } catch (IOException e) {}
    }
}
