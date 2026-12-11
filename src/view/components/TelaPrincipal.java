package src.view.components;

import src.view.widgets.Imagem;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import src.view.components.subcomponents.DisplayPrincipal;

public class TelaPrincipal extends JLayeredPane {
    private DisplayPrincipal display_principal;

    public TelaPrincipal(double proporcao) {
        // Inicia a classe pai e configura um tamanho
        super(); 
        this.setPreferredSize(new Dimension((int)(616*proporcao), (int)(667*proporcao)));
        this.setMinimumSize(new Dimension((int)(616*proporcao), (int)(667*proporcao)));
        this.setMaximumSize(new Dimension((int)(616*proporcao), (int)(667*proporcao)));
        this.setOpaque(false);

        // Coloca a base onde vai ficar o display
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/base_display.png"));
            Imagem base = new Imagem(imagem); 
            base.setBounds(0, 0, (int)(616*proporcao), (int)(667*proporcao));
            this.add(base);
        } catch (IOException e) {}

        // Coluna lá dentro
        JPanel conteudo = new JPanel(); 
        conteudo.setLayout(new BoxLayout(conteudo, BoxLayout.Y_AXIS)); 
        conteudo.setOpaque(false);
        conteudo.setBounds(0, 0, (int)(616*proporcao), (int)(667*proporcao));
        this.add(conteudo, JLayeredPane.PALETTE_LAYER);

        // Coloca o display
        this.display_principal = new DisplayPrincipal(proporcao);
        conteudo.add(Box.createVerticalStrut((int)(85*proporcao))); // Margem para não ficar colado na borda
        conteudo.add(this.display_principal);

        // Coloca uma linha onde terá o botão de liga e desliga, e o som
        JPanel linha_outros = new JPanel(); 
        linha_outros.setLayout(new BoxLayout(linha_outros, BoxLayout.X_AXIS)); 
        linha_outros.setOpaque(false);
        linha_outros.setBounds(0, 0, (int)(616*proporcao), (int)(667*proporcao));
        linha_outros.setAlignmentX(Component.CENTER_ALIGNMENT);
        linha_outros.setPreferredSize(new Dimension((int)(449*proporcao), (int)(667*proporcao)-((int)(473*proporcao)+(int)(85*proporcao)+(int)(20*proporcao))));
        linha_outros.setMinimumSize(new Dimension((int)(449*proporcao), (int)(667*proporcao)-((int)(473*proporcao)+(int)(85*proporcao)+(int)(20*proporcao))));
        linha_outros.setMaximumSize(new Dimension((int)(449*proporcao), (int)(667*proporcao)-((int)(473*proporcao)+(int)(85*proporcao)+(int)(20*proporcao))));
        conteudo.add(linha_outros);

        // Colocando o botão de liga e desliga em si
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/botao_liga.png"));
            Imagem botao_liga = new Imagem(imagem); 
            botao_liga.setAlignmentX(Component.CENTER_ALIGNMENT);
            botao_liga.setPreferredSize(new Dimension((int)(60*proporcao), (int)(63*proporcao)));
            botao_liga.setMinimumSize(new Dimension((int)(60*proporcao), (int)(63*proporcao)));
            botao_liga.setMaximumSize(new Dimension((int)(60*proporcao), (int)(63*proporcao)));
            linha_outros.add(botao_liga);
        } catch (IOException e) {}

        linha_outros.add(Box.createHorizontalGlue());

        // Colocando o som em si
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/saida_som.png"));
            Imagem som = new Imagem(imagem); 
            som.setAlignmentX(Component.CENTER_ALIGNMENT);
            som.setPreferredSize(new Dimension((int)(107*proporcao), (int)(70*proporcao)));
            som.setMinimumSize(new Dimension((int)(107*proporcao), (int)(70*proporcao)));
            som.setMaximumSize(new Dimension((int)(107*proporcao), (int)(70*proporcao)));
            linha_outros.add(som);
        } catch (IOException e) {}
    }

    public DisplayPrincipal getDisplay() {
        return this.display_principal;
    }
}