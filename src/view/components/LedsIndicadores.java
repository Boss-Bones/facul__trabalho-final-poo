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

public class LedsIndicadores extends JPanel {
    public LedsIndicadores(double proporcao) {
        // Inicia a classe pai e configura mais alguns detalhes
        super();
        this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS)); 
        this.setOpaque(false);
        this.setPreferredSize(new Dimension(Integer.MAX_VALUE, (int)(280*proporcao)));
        this.setMinimumSize(new Dimension(Integer.MAX_VALUE, (int)(280*proporcao)));
        this.setMaximumSize(new Dimension(Integer.MAX_VALUE, (int)(280*proporcao)));

        // Um espaço para não ficar colado na lateral
        this.add(Box.createHorizontalStrut((int)(40*proporcao)));

        // Adiciona o led indicador genêrico
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/led_indicador.png"));
            Imagem led_indicador = new Imagem(imagem);

            Dimension d_led_indicador = new Dimension((int)(174*proporcao), (int)(174*proporcao)); // Definindo dimensões
            led_indicador.setPreferredSize(d_led_indicador);
            led_indicador.setMinimumSize(d_led_indicador);
            led_indicador.setMaximumSize(d_led_indicador);

            this.add(led_indicador);
        } catch (IOException e) {}
        
        // Adiciona o led indicador de energia
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/led_ligado.png"));
            Imagem led_ligado = new Imagem(imagem);

            // Definindo dimensões
            Dimension d_led_ligado = new Dimension((int)(37*proporcao), (int)(35*proporcao));
            led_ligado.setPreferredSize(d_led_ligado);
            led_ligado.setMinimumSize(d_led_ligado);
            led_ligado.setMaximumSize(d_led_ligado);

            // Adicionando de uma forma que fique na posição certa
            JPanel coluna = new JPanel();
            coluna.setPreferredSize(new Dimension((int)(37*proporcao), (int)((280-110)*proporcao)));
            coluna.setMinimumSize(new Dimension((int)(37*proporcao), (int)((280-110)*proporcao)));
            coluna.setMaximumSize(new Dimension((int)(37*proporcao), (int)((280-110)*proporcao)));
            coluna.setLayout(new BoxLayout(coluna, BoxLayout.Y_AXIS));
            coluna.setOpaque(false);
            coluna.add(led_ligado);
            this.add(Box.createHorizontalStrut((int)(25*proporcao))); // Espaço para não ficar colado
            this.add(coluna);
        } catch (IOException e) {}

        // Adiciona o led indicador de io
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/led_io.png"));
            Imagem led_io = new Imagem(imagem);

            // Definindo dimensões
            Dimension d_led_io = new Dimension((int)(37*proporcao), (int)(35*proporcao));
            led_io.setPreferredSize(d_led_io);
            led_io.setMinimumSize(d_led_io);
            led_io.setMaximumSize(d_led_io);

            // Adicionando de uma forma que fique na posição certa
            JPanel coluna = new JPanel();
            coluna.setPreferredSize(new Dimension((int)(37*proporcao), (int)((280-110)*proporcao)));
            coluna.setMinimumSize(new Dimension((int)(37*proporcao), (int)((280-110)*proporcao)));
            coluna.setMaximumSize(new Dimension((int)(37*proporcao), (int)((280-110)*proporcao)));
            coluna.setLayout(new BoxLayout(coluna, BoxLayout.Y_AXIS));
            coluna.setOpaque(false);
            coluna.add(led_io);
            this.add(Box.createHorizontalStrut((int)(15*proporcao))); // Espaço para não ficar colado
            this.add(coluna);
        } catch (IOException e) {}

        // Adiciona o led indicador de sucesso
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/led_ok.png"));
            Imagem led_ok = new Imagem(imagem);

            // Definindo dimensões
            Dimension d_led_ok = new Dimension((int)(37*proporcao), (int)(35*proporcao));
            led_ok.setPreferredSize(d_led_ok);
            led_ok.setMinimumSize(d_led_ok);
            led_ok.setMaximumSize(d_led_ok);

            // Adicionando de uma forma que fique na posição certa
            JPanel coluna = new JPanel();
            coluna.setPreferredSize(new Dimension((int)(37*proporcao), (int)((280-110)*proporcao)));
            coluna.setMinimumSize(new Dimension((int)(37*proporcao), (int)((280-110)*proporcao)));
            coluna.setMaximumSize(new Dimension((int)(37*proporcao), (int)((280-110)*proporcao)));
            coluna.setLayout(new BoxLayout(coluna, BoxLayout.Y_AXIS));
            coluna.setOpaque(false);
            coluna.add(led_ok);
            this.add(Box.createHorizontalStrut((int)(15*proporcao))); // Espaço para não ficar colado
            this.add(coluna);
        } catch (IOException e) {}
    }
}