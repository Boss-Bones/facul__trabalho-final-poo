package src;

import src.model.Geracao;
import src.model.Movimento;
import src.model.PokeEx;
import src.model.Pokemon;
import src.view.Pokedex;
import java.awt.GridBagLayout;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;
import src.service.Arquivo;
import src.dao.*;

public class Main {
    public static void main(String[] args) {
        // ----------- Dados principais -----------
        Arquivo arquivo = new Arquivo();

        ArrayList<Pokemon> pokemons = new ArrayList<>();
        ArrayList<Movimento> movimentos = new ArrayList<>();
        ArrayList<Geracao> geracoes = new ArrayList<>();

        if(args[0].equals("arq")){
            try {
                arquivo.carregarPokemon(pokemons);
                arquivo.carregarMovimento(movimentos);
                arquivo.carregarGeracao(geracoes);
            } catch (PokeEx e) {
                System.err.println("Erro de validacao (PokeEx): " + e.getMessage());
            } catch (IOException e) {
                System.err.println("Erro ao manipular arquivo: " + e.getMessage());
            }
        } else {
            System.out.println(args[0] == "arq");
            try {
                pokemons = new ArrayList<Pokemon>(PokemonDAO.listarPokemon());
                movimentos = new ArrayList<Movimento>(MovimentoDAO.listarMovimento());
                geracoes = new ArrayList<Geracao>(GeracaoDAO.listarGeracao());
            } catch (Exception e) {
                return;
            }
        }

        // ----------- Iniciais -----------

        // Váriaveis principais
        int largura = 900;
        int altura = 750;
        int largura_janela = 400;
        int altura_janela = 300;

        // Configuração de janela inicial
        JFrame janela = new JFrame("Pokedex"); // Cria a janela na memória
        janela.setSize(largura_janela, altura_janela); // Configura um tamanho (inicialmente 0x0)
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Configura uma ação padrão ao fechar a janela, que é finalizar a execução do código

        // ----------- Inicio da organização da janela -----------

        // Fundo, para centralizar tudo
        JPanel fundo = new JPanel(new GridBagLayout());
        janela.add(fundo);

        // A Pokedex em si
        Pokedex pokedex = new Pokedex(largura, altura, 1500, pokemons, movimentos, geracoes);
        fundo.add(pokedex);

        pokedex.getControleSec();
        
        // Mostrar a janela pronta
        //janela.pack();
        janela.setVisible(true); // Mostrar a janela
    }
}
