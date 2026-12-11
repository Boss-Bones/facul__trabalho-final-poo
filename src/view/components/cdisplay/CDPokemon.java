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

public class CDPokemon extends JPanelMod {
    private JLabel pokemon1;
    private JLabel pokemon2;
    private JLabel pokemon3;
    private ArrayList<Pokemon> pokemons;
    private Integer pos = 0;
    private DisplayPrincipal display_principal;
    private double proporcao;
    private TelaSecundaria sec;

    public CDPokemon(double proporcao, ArrayList<Pokemon> pokemons, DisplayPrincipal display_principal, TelaSecundaria sec) {
        // Inicia a classe pai e configura um tamanho
        super(new BorderLayout()); 
        this.setBounds(0, 0, (int)(449*proporcao), (int)(473*proporcao));
        this.setOpaque(false);

        // Armazena gerações
        this.pokemons = pokemons;
        this.display_principal = display_principal;
        this.proporcao = proporcao;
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
            BufferedImage imagem = ImageIO.read(new File("./assets/lista.png"));
            Imagem fundo = new Imagem(imagem);
            fundo.setBounds(0, 0, (int)(449*proporcao), (int)(473*proporcao));
            empilhavel.add(fundo);
        } catch (IOException e) {}

        // Textos
        JLabel coluna = new JLabel();
        coluna.setBounds(0, 0, (int)(449*proporcao), (int)(473*proporcao));
        coluna.setLayout(new BoxLayout(coluna, BoxLayout.Y_AXIS)); 
        coluna.setOpaque(false);

        coluna.add(Box.createVerticalStrut((int)(70*proporcao)));

        this.pokemon1 = new JLabel(this.pokemons.getFirst().getNome(), SwingConstants.CENTER);
        pokemon1.setPreferredSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
        pokemon1.setMinimumSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
        pokemon1.setMaximumSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
        pokemon1.setFont(new Font("Arial", Font.BOLD, (int)(35*proporcao)));
        coluna.add(pokemon1);

        if(pokemons.size() > 1) {
            coluna.add(Box.createVerticalStrut((int)(90*proporcao)));

            this.pokemon2 = new JLabel(this.pokemons.get(1).getNome(), SwingConstants.CENTER);
            pokemon2.setPreferredSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
            pokemon2.setMinimumSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
            pokemon2.setMaximumSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
            pokemon2.setFont(new Font("Arial", Font.BOLD, (int)(35*proporcao)));
            coluna.add(pokemon2);

            if(pokemons.size() > 2) {
                coluna.add(Box.createVerticalStrut((int)(90*proporcao)));

                this.pokemon3 = new JLabel(this.pokemons.get(2).getNome(), SwingConstants.CENTER);
                pokemon3.setPreferredSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
                pokemon3.setMinimumSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
                pokemon3.setMaximumSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
                pokemon3.setFont(new Font("Arial", Font.BOLD, (int)(35*proporcao)));
                coluna.add(pokemon3);
            } else {
                coluna.add(Box.createVerticalStrut((int)(90*proporcao)));

                this.pokemon3 = new JLabel("", SwingConstants.CENTER);
                pokemon3.setPreferredSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
                pokemon3.setMinimumSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
                pokemon3.setMaximumSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
                pokemon3.setFont(new Font("Arial", Font.BOLD, (int)(35*proporcao)));
                coluna.add(pokemon3);
            }
        } else {
            coluna.add(Box.createVerticalStrut((int)(90*proporcao)));

            this.pokemon2 = new JLabel("", SwingConstants.CENTER);
            pokemon2.setPreferredSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
            pokemon2.setMinimumSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
            pokemon2.setMaximumSize(new Dimension((int)(449*proporcao), (int)(35*proporcao)));
            pokemon2.setFont(new Font("Arial", Font.BOLD, (int)(35*proporcao)));
            coluna.add(pokemon2);
        }

        String descr = "Nome: "+this.pokemons.get(pos).getNome()+"\n";
        descr = descr+"HP: "+this.pokemons.get(pos).getHp()+"\n";
        descr = descr+"Tipo 1: "+this.pokemons.get(pos).getTipo1()+"\n";
        descr = descr+"Tipo 2: "+this.pokemons.get(pos).getTipo2()+"\n";
        descr = descr+"Ataque: "+this.pokemons.get(pos).getAttack()+"\n";
        descr = descr+"Ataque especial: "+this.pokemons.get(pos).getSpecial_attack()+"\n";
        descr = descr+"Defesa: "+this.pokemons.get(pos).getDefense()+"\n";
        descr = descr+"Defesa especial: "+this.pokemons.get(pos).getSpecial_defense()+"\n";
        descr = descr+"Velocidade: "+this.pokemons.get(pos).getSpeed()+"\n";

        this.sec.setTexto(descr);

        empilhavel.add(coluna, JLayeredPane.PALETTE_LAYER);
    }

    @Override 
    public void eventoEsquerda() {
        
    }

    @Override 
    public void eventoDireita() {
        
    }

    @Override 
    public void eventoCima() {
        if(pos > 0) {
            pos = pos - 1;
            this.pokemon1.setText(this.pokemons.get(pos).getNome());

            if(pos+1 < this.pokemons.size()) {
                this.pokemon2.setText(this.pokemons.get(pos+1).getNome());
                if(pos+2 < this.pokemons.size()) {
                    this.pokemon3.setText(this.pokemons.get(pos+2).getNome());
                } else {
                    this.pokemon3.setText("");
                }
            } else {
                this.pokemon2.setText("");
            }
        }

        String descr = "Nome: "+this.pokemons.get(pos).getNome()+"\n";
        descr = descr+"HP: "+this.pokemons.get(pos).getHp()+"\n";
        descr = descr+"Tipo 1: "+this.pokemons.get(pos).getTipo1()+"\n";
        descr = descr+"Tipo 2: "+this.pokemons.get(pos).getTipo2()+"\n";
        descr = descr+"Ataque: "+this.pokemons.get(pos).getAttack()+"\n";
        descr = descr+"Ataque especial: "+this.pokemons.get(pos).getSpecial_attack()+"\n";
        descr = descr+"Defesa: "+this.pokemons.get(pos).getDefense()+"\n";
        descr = descr+"Defesa especial: "+this.pokemons.get(pos).getSpecial_defense()+"\n";
        descr = descr+"Velocidade: "+this.pokemons.get(pos).getSpeed()+"\n";

        this.sec.setTexto(descr);
    }

    @Override 
    public void eventoBaixo() {
        if(pos < this.pokemons.size()-1) {
            pos = pos + 1;
            this.pokemon1.setText(this.pokemons.get(pos).getNome());

            if(pos+1 < this.pokemons.size()) {
                this.pokemon2.setText(this.pokemons.get(pos+1).getNome());
                if(pos+2 < this.pokemons.size()) {
                    this.pokemon3.setText(this.pokemons.get(pos+2).getNome());
                } else {
                    this.pokemon3.setText("");
                }
            } else {
                this.pokemon2.setText("");
            }
        }

        String descr = "Nome: "+this.pokemons.get(pos).getNome()+"\n";
        descr = descr+"HP: "+this.pokemons.get(pos).getHp()+"\n";
        descr = descr+"Tipo 1: "+this.pokemons.get(pos).getTipo1()+"\n";
        descr = descr+"Tipo 2: "+this.pokemons.get(pos).getTipo2()+"\n";
        descr = descr+"Ataque: "+this.pokemons.get(pos).getAttack()+"\n";
        descr = descr+"Ataque especial: "+this.pokemons.get(pos).getSpecial_attack()+"\n";
        descr = descr+"Defesa: "+this.pokemons.get(pos).getDefense()+"\n";
        descr = descr+"Defesa especial: "+this.pokemons.get(pos).getSpecial_defense()+"\n";
        descr = descr+"Velocidade: "+this.pokemons.get(pos).getSpeed()+"\n";

        this.sec.setTexto(descr);
    }

    @Override 
    public void eventoOk() {
    }
}
