package src.view.components;

import src.view.components.cdisplay.CDMovimento;
import src.view.components.subcomponents.DisplayPrincipal;
import src.view.widgets.Imagem;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import src.model.Movimento;
import javax.imageio.ImageIO;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import java.awt.event.MouseEvent;

public class Controles extends JPanel {
    public Controles(double proporcao, DisplayPrincipal display, ArrayList<Movimento> mov, TelaSecundaria sec) {
        // Iniciando a classe pai e fazendo mais umas coisas
        super();
        this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS)); 
        this.setOpaque(false);
        this.setPreferredSize(new Dimension((int)(600*proporcao), (int)(236*proporcao)));
        this.setMinimumSize(new Dimension((int)(600*proporcao), (int)(236*proporcao)));
        this.setMaximumSize(new Dimension((int)(600*proporcao), (int)(236*proporcao)));

        // Espaço para centralizar, lado esquerdo
        this.add(Box.createHorizontalGlue());

        // Adicionando o botão ok
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/botao_ok.png"));
            Imagem botao_ok = new Imagem(imagem); 
            botao_ok.setPreferredSize(new Dimension((int)(129*proporcao), (int)(122*proporcao)));
            botao_ok.setMinimumSize(new Dimension((int)(129*proporcao), (int)(122*proporcao)));
            botao_ok.setMaximumSize(new Dimension((int)(129*proporcao), (int)(122*proporcao)));
            this.add(botao_ok);

            botao_ok.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    display.eventoOk();
                }
            });
        } catch (IOException e) {}

        // Espaço de margem
        this.add(Box.createHorizontalStrut((int)(20*proporcao)));

        // Adicionando o mini display
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/display_mini.png"));
            Imagem display_mini = new Imagem(imagem);
            display_mini.setPreferredSize(new Dimension((int)(185*proporcao), (int)(129*proporcao)));
            display_mini.setMinimumSize(new Dimension((int)(185*proporcao), (int)(129*proporcao)));
            display_mini.setMaximumSize(new Dimension((int)(185*proporcao), (int)(129*proporcao)));
            this.add(display_mini);

            display_mini.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    display.unsetDisplay();
                    display.setCDisplay(new CDMovimento(proporcao, mov, display, sec));
                }
        });
        } catch (IOException e) {}

        // Espaço de margem
        this.add(Box.createHorizontalStrut((int)(20*proporcao)));

        // Adicionando as setas
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/setas.png"));
            Imagem setas = new Imagem(imagem);
            setas.setBounds(0, 0, (int)(240*proporcao), (int)(236*proporcao));
            //setas.setPreferredSize(new Dimension((int)(240*proporcao), (int)(236*proporcao)));
            //setas.setMinimumSize(new Dimension((int)(240*proporcao), (int)(236*proporcao)));
            //setas.setMaximumSize(new Dimension((int)(240*proporcao), (int)(236*proporcao)));

            JLayeredPane eventos_click = new JLayeredPane();
            eventos_click.setPreferredSize(new Dimension((int)(240*proporcao), (int)(236*proporcao)));
            eventos_click.setMinimumSize(new Dimension((int)(240*proporcao), (int)(236*proporcao)));
            eventos_click.setMaximumSize(new Dimension((int)(240*proporcao), (int)(236*proporcao)));
            //
            eventos_click.add(setas);
            //
            JPanel c_sensor = new JPanel();
            c_sensor.setBounds(0, 0, (int)(240*proporcao), (int)(236*proporcao));
            c_sensor.setLayout(new BoxLayout(c_sensor, BoxLayout.Y_AXIS)); 
            c_sensor.setOpaque(false);
            eventos_click.add(c_sensor, JLayeredPane.PALETTE_LAYER);
            //
            JPanel sensor_cima = new JPanel();
            sensor_cima.setPreferredSize(new Dimension((int)(240*proporcao), (int)((236/3)*proporcao)));
            sensor_cima.setMinimumSize(new Dimension((int)(240*proporcao), (int)((236/3)*proporcao)));
            sensor_cima.setMaximumSize(new Dimension((int)(240*proporcao), (int)((236/3)*proporcao)));
            sensor_cima.setOpaque(false);
            c_sensor.add(sensor_cima);
            //
            JPanel c_sensor_meio = new JPanel();
            c_sensor_meio.setLayout(new BoxLayout(c_sensor_meio, BoxLayout.X_AXIS)); 
            c_sensor_meio.setPreferredSize(new Dimension((int)(240*proporcao), (int)((236/3)*proporcao)));
            c_sensor_meio.setMinimumSize(new Dimension((int)(240*proporcao), (int)((236/3)*proporcao)));
            c_sensor_meio.setMaximumSize(new Dimension((int)(240*proporcao), (int)((236/3)*proporcao)));
            c_sensor_meio.setOpaque(false);
            c_sensor.add(c_sensor_meio);
            JPanel sensor_esquerda = new JPanel();
            sensor_esquerda.setPreferredSize(new Dimension((int)(120*proporcao), (int)((236/3)*proporcao)));
            sensor_esquerda.setMinimumSize(new Dimension((int)(120*proporcao), (int)((236/3)*proporcao)));
            sensor_esquerda.setMaximumSize(new Dimension((int)(120*proporcao), (int)((236/3)*proporcao)));
            sensor_esquerda.setOpaque(false);
            c_sensor_meio.add(sensor_esquerda);
            JPanel sensor_direita = new JPanel();
            sensor_direita.setPreferredSize(new Dimension((int)(120*proporcao), (int)((236/3)*proporcao)));
            sensor_direita.setMinimumSize(new Dimension((int)(120*proporcao), (int)((236/3)*proporcao)));
            sensor_direita.setMaximumSize(new Dimension((int)(120*proporcao), (int)((236/3)*proporcao)));
            sensor_direita.setOpaque(false);
            c_sensor_meio.add(sensor_direita);
            //
            JPanel sensor_baixo = new JPanel();
            sensor_baixo.setPreferredSize(new Dimension((int)(240*proporcao), (int)((236/3)*proporcao)));
            sensor_baixo.setMinimumSize(new Dimension((int)(240*proporcao), (int)((236/3)*proporcao)));
            sensor_baixo.setMaximumSize(new Dimension((int)(240*proporcao), (int)((236/3)*proporcao)));
            sensor_baixo.setOpaque(false);
            c_sensor.add(sensor_baixo);

            sensor_cima.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    display.eventoCima();
                }
            });
            sensor_baixo.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    display.eventoBaixo();
                }
            });
            sensor_direita.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    display.eventoDireita();
                }
            });
            sensor_esquerda.addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    display.eventoEsquerda();
                }
            });


            this.add(eventos_click);
        } catch (IOException e) {}

        // Espaço para centralizar, lado direito
        this.add(Box.createHorizontalGlue());
    }
}
