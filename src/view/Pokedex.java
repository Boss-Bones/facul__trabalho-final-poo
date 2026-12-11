package src.view;

import src.view.widgets.Imagem;
import src.view.components.LedsIndicadores;
import src.view.components.TelaPrincipal;
import src.model.Geracao;
import src.model.Movimento;
import src.model.Pokemon;
import src.view.components.Controles;
import src.view.components.TelaSecundaria;
import src.view.components.cdisplay.CDGeracao;
import src.view.components.ControlesSecundarios;
import src.view.components.LinhaDebug;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import java.util.ArrayList;

public class Pokedex extends JLayeredPane {
    // Atributos
    private JPanel espaco_superior;
    private JPanel espaco_principal;
    private JPanel espaco_secundario;
    private double proporcao;

    // Componentes principais de verdade
    private LedsIndicadores leds_indicadores;
    private TelaPrincipal tela_principal;
    private Controles controles;
    private TelaSecundaria tela_secundaria;
    private ControlesSecundarios control_sec;

    // Dados
    private ArrayList<Pokemon> pokemons;
    private ArrayList<Movimento> movimentos;
    private ArrayList<Geracao> geracoes;


    public Pokedex(int largura, int altura, int altura_img, ArrayList<Pokemon> pokemons, ArrayList<Movimento> movimentos, ArrayList<Geracao> geracoes) {
        // Inicia a classe pai e configura o tamanho desejado
        super(); this.setPreferredSize(new Dimension(largura, altura));

        // Salva os dados
        this.pokemons = pokemons;
        this.movimentos = movimentos;
        this.geracoes = geracoes;

        // Salva a proporção sendo usada
        this.proporcao = altura/(double)altura_img;

        // Adiciona a imagem de fundo, cobrindo tudo
        try {
            BufferedImage imagem = ImageIO.read(new File("./assets/base.png"));
            Imagem fundo = new Imagem(imagem); 
            fundo.setBounds(0, 0, largura, altura);
            this.add(fundo);
        } catch (IOException e) {}

        // Estrutura do conteúdo, 2 conteiners um do lado do outro
        JPanel conteudo = new JPanel(new GridLayout(1, 2)); 
        conteudo.setBounds(0, 0, largura, altura); 
        conteudo.setOpaque(false);
        this.add(conteudo, JLayeredPane.PALETTE_LAYER);

        JPanel lado_esquerdo = new JPanel(); 
        lado_esquerdo.setLayout(new BoxLayout(lado_esquerdo, BoxLayout.Y_AXIS)); 
        lado_esquerdo.setOpaque(false);
        lado_esquerdo.setPreferredSize(new Dimension(largura, altura));
        lado_esquerdo.setMinimumSize(new Dimension(largura, altura));
        lado_esquerdo.setMaximumSize(new Dimension(largura, altura));
        conteudo.add(lado_esquerdo);

        JPanel lado_direito = new JPanel(); 
        lado_direito.setLayout(new BoxLayout(lado_direito, BoxLayout.Y_AXIS)); 
        lado_direito.setOpaque(false);
        lado_direito.setPreferredSize(new Dimension(largura, altura));
        lado_direito.setMinimumSize(new Dimension(largura, altura));
        lado_direito.setMaximumSize(new Dimension(largura, altura));
        conteudo.add(lado_direito);

        // Estrutura da estrutura do conteúdo, para ficar mais compatível com o design
        this.espaco_superior = new JPanel(); 
        this.espaco_superior.setLayout(new BoxLayout(this.espaco_superior, BoxLayout.Y_AXIS)); 
        this.espaco_superior.setOpaque(false);
        this.espaco_superior.setPreferredSize(new Dimension(largura/2, (int)(280*proporcao)));
        this.espaco_superior.setMinimumSize(new Dimension(largura/2, (int)(280*proporcao)));
        this.espaco_superior.setMaximumSize(new Dimension(largura/2, (int)(280*proporcao)));
        lado_esquerdo.add(this.espaco_superior);

        JPanel l_espaco_principal = new JPanel(); // Linha do espaço principal
        l_espaco_principal.setLayout(new BoxLayout(l_espaco_principal, BoxLayout.X_AXIS));
        l_espaco_principal.setOpaque(false);
        l_espaco_principal.setPreferredSize(new Dimension(largura/2, altura-(int)(280*proporcao)));
        l_espaco_principal.setMinimumSize(new Dimension(largura/2, altura-(int)(280*proporcao)));
        l_espaco_principal.setMaximumSize(new Dimension(largura/2, altura-(int)(280*proporcao)));
        lado_esquerdo.add(l_espaco_principal);
        this.espaco_principal = new JPanel(); // O próprio espaço principal
        this.espaco_principal.setLayout(new BoxLayout(this.espaco_principal, BoxLayout.Y_AXIS)); 
        this.espaco_principal.setOpaque(false);
        this.espaco_principal.setPreferredSize(new Dimension((largura/2)-(int)(110*proporcao), altura-(int)(280*proporcao)));
        this.espaco_principal.setMinimumSize(new Dimension((largura/2)-(int)(110*proporcao), altura-(int)(280*proporcao)));
        this.espaco_principal.setMaximumSize(new Dimension((largura/2)-(int)(110*proporcao), altura-(int)(280*proporcao)));
        l_espaco_principal.add(this.espaco_principal);
        l_espaco_principal.add(Box.createHorizontalStrut((int)(110*proporcao))); // Espacinho não útil, por conta da dobradiça

        this.espaco_secundario = new JPanel();
        this.espaco_secundario.setLayout(new BoxLayout(this.espaco_secundario, BoxLayout.Y_AXIS)); 
        this.espaco_secundario.setOpaque(false);
        this.espaco_secundario.setPreferredSize(new Dimension(largura/2, altura-(int)(475*proporcao)));
        this.espaco_secundario.setMinimumSize(new Dimension(largura/2, altura-(int)(475*proporcao)));
        this.espaco_secundario.setMaximumSize(new Dimension(largura/2, altura-(int)(475*proporcao)));
        lado_direito.add(Box.createVerticalGlue());
        lado_direito.add(this.espaco_secundario);

        // Adiciona os leds indicadores
        this.leds_indicadores = new LedsIndicadores(proporcao);
        this.espaco_superior.add(this.leds_indicadores);

        // Adiciona o display principal
        this.tela_principal = new TelaPrincipal(proporcao);
        this.espaco_principal.add(Box.createVerticalStrut((int)(140*proporcao))); // Espaço entre o topo e a tela
        this.espaco_principal.add(this.tela_principal);

        // Adiciona a tela secundária
        this.tela_secundaria = new TelaSecundaria(proporcao);
        this.espaco_secundario.add(this.tela_secundaria);

        // Adiciona os controles secundários
        this.control_sec = new ControlesSecundarios(proporcao);
        this.espaco_secundario.add(Box.createVerticalStrut((int)(40*proporcao)));
        this.espaco_secundario.add(this.control_sec);

        // Adiciona a linha de debug
        this.espaco_secundario.add(new LinhaDebug(proporcao));

        // Adiciona os controles
        this.controles = new Controles(proporcao, this.tela_principal.getDisplay(), movimentos, tela_secundaria);
        this.espaco_principal.add(Box.createVerticalStrut((int)(60*proporcao))); // Espaço entre o topo e a tela
        this.espaco_principal.add(controles);

        this.tela_principal.getDisplay().setCDisplay(new CDGeracao(proporcao, this.geracoes, this.tela_principal.getDisplay(), pokemons, this.tela_secundaria));
    }

    public ControlesSecundarios getControleSec() {
        return this.control_sec;
    }
}