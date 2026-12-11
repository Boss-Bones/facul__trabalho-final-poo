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
import src.model.Geracao;
import src.view.components.subcomponents.DisplayPrincipal;
import src.view.widgets.Imagem;
import src.view.widgets.JPanelMod;
import src.view.components.TelaSecundaria;
import src.view.components.cdisplay.CDJogo;
import src.model.Jogo;
import src.model.Pokemon;

public class CDGeracao extends JPanelMod {
    private JLabel txt_geracao;
    private JLabel txt_plataforma;
    private ArrayList<Geracao> geracoes;
    private Integer pos = 0;
    private DisplayPrincipal display_principal;
    private double proporcao;
    private ArrayList<Pokemon> pokemons;
    private TelaSecundaria sec;

    public CDGeracao(double proporcao, ArrayList<Geracao> geracoes, DisplayPrincipal display_principal, ArrayList<Pokemon> pokemons, TelaSecundaria sec) {
        // Inicia a classe pai e configura um tamanho
        super(new BorderLayout()); 
        this.setBounds(0, 0, (int)(449*proporcao), (int)(473*proporcao));
        this.setOpaque(false);

        // Armazena gerações
        this.geracoes = geracoes;
        this.display_principal = display_principal;
        this.proporcao = proporcao;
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

        this.txt_geracao = new JLabel("Geração "+this.geracoes.getFirst().getGeracao(), SwingConstants.CENTER);
        txt_geracao.setPreferredSize(new Dimension((int)(449*proporcao), (int)(50*proporcao)));
        txt_geracao.setMinimumSize(new Dimension((int)(449*proporcao), (int)(50*proporcao)));
        txt_geracao.setMaximumSize(new Dimension((int)(449*proporcao), (int)(50*proporcao)));
        txt_geracao.setFont(new Font("Arial", Font.BOLD, (int)(50*proporcao)));
        coluna.add(txt_geracao);

        this.txt_plataforma = new JLabel(this.geracoes.getFirst().getPlataforma(), SwingConstants.CENTER);
        txt_plataforma.setPreferredSize(new Dimension((int)(449*proporcao), (int)(40*proporcao)));
        txt_plataforma.setMinimumSize(new Dimension((int)(449*proporcao), (int)(40*proporcao)));
        txt_plataforma.setMaximumSize(new Dimension((int)(449*proporcao), (int)(40*proporcao)));
        txt_plataforma.setFont(new Font("Arial", Font.PLAIN, (int)(40*proporcao)));
        coluna.add(txt_plataforma);

        coluna.add(Box.createVerticalGlue());

        empilhavel.add(coluna, JLayeredPane.PALETTE_LAYER);
    }

    @Override 
    public void eventoEsquerda() {
        if(pos > 0) {
            pos = pos - 1;
            this.txt_geracao.setText("Geração "+this.geracoes.get(pos).getGeracao());
            this.txt_plataforma.setText(this.geracoes.get(pos).getPlataforma());
        }
    }

    @Override 
    public void eventoDireita() {
        if(pos < this.geracoes.size()-1) {
            pos = pos + 1;
            this.txt_geracao.setText("Geração "+this.geracoes.get(pos).getGeracao());
            this.txt_plataforma.setText(this.geracoes.get(pos).getPlataforma());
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
        this.display_principal.setCDisplay(new CDJogo(proporcao, new ArrayList<Jogo>(this.geracoes.get(pos).getJogos()), display_principal, pokemons, sec));
    }
}
