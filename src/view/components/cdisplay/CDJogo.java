package src.view.components.cdisplay;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.SwingConstants;
import src.model.Jogo;
import src.model.Pokemon;
import src.view.components.TelaSecundaria;
import src.view.components.subcomponents.DisplayPrincipal;
import src.view.widgets.Imagem;
import src.view.widgets.JPanelMod;

public class CDJogo extends JPanelMod {
    private JLabel txt_jogo;
    private JLabel txt_regiao;
    private ArrayList<Jogo> jogos;
    private Integer pos = 0;
    private double proporcao;
    private DisplayPrincipal display_principal;
    private ArrayList<Pokemon> pokemons;
    private TelaSecundaria sec;

    public CDJogo(double proporcao, ArrayList<Jogo> jogos, DisplayPrincipal display, ArrayList<Pokemon> pokemons, TelaSecundaria sec){
        // Inicia a classe pai e configura um tamanho
        super(new BorderLayout()); 
        this.setBounds(0, 0, (int)(449*proporcao), (int)(473*proporcao));
        this.setOpaque(false);

        // Armazena gerações
        this.jogos = jogos;
        this.proporcao = proporcao;
        this.display_principal = display;
        this.pokemons = pokemons;
        this.sec = sec;

        // Empilhar os elementos
        JLayeredPane empilhavel = new JLayeredPane();
        empilhavel.setPreferredSize(new Dimension((int)(449*proporcao), (int)(473*proporcao)));
        empilhavel.setMinimumSize(new Dimension((int)(449*proporcao), (int)(473*proporcao)));
        empilhavel.setMaximumSize(new Dimension((int)(449*proporcao), (int)(473*proporcao)));
        empilhavel.setOpaque(false);
        this.add(empilhavel);

        // Coloca o fundo
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/selecao_h.png"));
            Imagem fundo = new Imagem(imagem);
            fundo.setBounds(0, 0, (int)(449*proporcao), (int)(473*proporcao));
            empilhavel.add(fundo);
        } catch (IOException e) {}

        // Textos
        JLabel coluna = new JLabel();
        coluna.setBounds(0, 0, (int)(449*proporcao), (int)(473*proporcao));
        coluna.setLayout(new BoxLayout(coluna, BoxLayout.Y_AXIS)); 
        coluna.setOpaque(false);

        coluna.add(Box.createVerticalGlue());

        this.txt_jogo = new JLabel(this.jogos.getFirst().getNome(), SwingConstants.CENTER);
        txt_jogo.setPreferredSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
        txt_jogo.setMinimumSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
        txt_jogo.setMaximumSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
        txt_jogo.setFont(new Font("Arial", Font.BOLD, (int)(35*proporcao)));
        coluna.add(txt_jogo);

        this.txt_regiao = new JLabel(this.jogos.getFirst().getRegiao()+" - "+this.jogos.getFirst().getAno(), SwingConstants.CENTER);
        txt_regiao.setPreferredSize(new Dimension((int)(449*proporcao), (int)(25*proporcao)));
        txt_regiao.setMinimumSize(new Dimension((int)(449*proporcao), (int)(25*proporcao)));
        txt_regiao.setMaximumSize(new Dimension((int)(449*proporcao), (int)(25*proporcao)));
        txt_regiao.setFont(new Font("Arial", Font.PLAIN, (int)(25*proporcao)));
        coluna.add(txt_regiao);

        coluna.add(Box.createVerticalGlue());

        empilhavel.add(coluna, JLayeredPane.PALETTE_LAYER);
    }

    @Override 
    public void eventoEsquerda() {
        if(pos > 0) {
            pos = pos - 1;
            this.txt_jogo.setText(this.jogos.get(pos).getNome());
            this.txt_regiao.setText(this.jogos.get(pos).getRegiao()+" - "+this.jogos.get(pos).getAno());
        }
    }

    @Override 
    public void eventoDireita() {
        if(pos < this.jogos.size()-1) {
            pos = pos + 1;
            this.txt_jogo.setText(this.jogos.get(pos).getNome());
            this.txt_regiao.setText(this.jogos.get(pos).getRegiao()+" - "+this.jogos.get(pos).getAno());
        }
    }

    @Override 
    public void eventoCima() {

    }

    @Override 
    public void eventoBaixo() {

    }

    @Override 
    public void eventoOk() {
        this.display_principal.unsetDisplay();
        this.display_principal.setCDisplay(new CDPokemon(proporcao, pokemons, display_principal, sec));
    }
}
