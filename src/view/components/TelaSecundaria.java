package src.view.components;

import src.view.widgets.Imagem;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JLayeredPane;
import javax.swing.JTextArea;

public class TelaSecundaria extends JLayeredPane {
    private JTextArea texto;

    public TelaSecundaria(double proporcao) {
        // Iniciando a classe pai e mais algumas configurações
        super(); 
        this.setPreferredSize(new Dimension((int)(698*proporcao), (int)(474*proporcao)));
        this.setMinimumSize(new Dimension((int)(698*proporcao), (int)(474*proporcao)));
        this.setMaximumSize(new Dimension((int)(698*proporcao), (int)(474*proporcao)));
        this.setOpaque(false);

        // Coloca o display
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/display_sec.png"));
            Imagem display = new Imagem(imagem); 
            display.setBounds(0, 0, (int)(698*proporcao), (int)(474*proporcao));
            this.add(display);
        } catch (IOException e) {}

        // Texto
        this.texto = new JTextArea("");
        texto.setBounds(0, 0, (int)(698*proporcao), (int)(474*proporcao));
        texto.setOpaque(false);
        texto.setEditable(false);
        texto.setFocusable(false);
        texto.setLineWrap(true);  
        texto.setWrapStyleWord(true); // quebra entre palavras
        texto.setFont(new Font("Arial", Font.PLAIN, (int)(28*proporcao)));
        texto.setForeground(Color.WHITE);
        texto.setBorder(BorderFactory.createEmptyBorder(
            (int)(20*proporcao), (int)(20*proporcao),
            (int)(20*proporcao), (int)(20*proporcao))); // margem interna
        this.add(texto, JLayeredPane.PALETTE_LAYER);
    }

    public void setTexto(String texto) {
        this.texto.setText(texto);
    }
}
