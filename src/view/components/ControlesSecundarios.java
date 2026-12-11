package src.view.components;

import src.view.widgets.Imagem;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import java.awt.event.MouseEvent;

public class ControlesSecundarios extends JPanel {
    public ControlesSecundarios(double proporcao) {
        // Iniciando a classe pai e mais algumas configurações
        super(); 
        this.setPreferredSize(new Dimension((int)(694*proporcao), (int)(231*proporcao)));
        this.setMinimumSize(new Dimension((int)(694*proporcao), (int)(231*proporcao)));
        this.setMaximumSize(new Dimension((int)(694*proporcao), (int)(231*proporcao)));
        this.setOpaque(false);

        // Coloca os botões
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/botao_acoes.png"));
            Imagem botao_acoes = new Imagem(imagem);
            botao_acoes.setPreferredSize(new Dimension((int)(694*proporcao), (int)(221*proporcao)));
            botao_acoes.setMinimumSize(new Dimension((int)(694*proporcao), (int)(221*proporcao)));
            botao_acoes.setMaximumSize(new Dimension((int)(694*proporcao), (int)(221*proporcao)));
            this.add(botao_acoes);
        } catch (IOException e) {}

        // Ação de clique
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                System.out.println("OI");
            }
        });
    }
}
