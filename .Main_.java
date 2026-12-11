package src;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import src.model.Geracao;
import src.model.Jogo;
import src.model.Movimento;
import src.model.PokeEx;
import src.model.Pokemon;
import src.service.Arquivo;

public class Main {
    public static void main(String[] args) {
        Arquivo arquivo = new Arquivo();

        try {
            // 1. Criando objetos de teste
            List<Pokemon> pokemonsSalvar = new ArrayList<>();
            pokemonsSalvar.add(new Pokemon("Bulbasaur", "Grama", "Venenoso", 45, 49, 49, 65, 65, 45));
            pokemonsSalvar.add(new Pokemon("Charmander", "Fogo", "", 39, 52, 43, 60, 50, 65));

            List<Movimento> movimentosSalvar = new ArrayList<>();
            movimentosSalvar.add(new Movimento("Lanca-Chamas", "Fogo", 90, 100, "Pode causar queimadura"));
            movimentosSalvar.add(new Movimento("Folha Navalha", "Grama", 55, 95, "Alta chance de critico"));

            Geracao gen1 = new Geracao(1, "Game Boy");
            gen1.addJogo("Pokemon Red", "Kanto", 1996);
            gen1.addJogo("Pokemon Blue", "Kanto", 1996);

            List<Geracao> geracoesSalvar = new ArrayList<>();
            geracoesSalvar.add(gen1);

            // 2. Gravando nos arquivos (pokemon.csv, movimento.csv e geracao1.csv)
            arquivo.salvarPokemon(pokemonsSalvar);
            arquivo.salvarMovimento(movimentosSalvar);
            arquivo.salvarGeracao(geracoesSalvar);
            System.out.println("Arquivos CSV gerados com sucesso!\n");

            // 3. Lendo os arquivos de volta para novas listas
            ArrayList<Pokemon> pokemonsLidos = new ArrayList<>();
            ArrayList<Movimento> movimentosLidos = new ArrayList<>();
            ArrayList<Geracao> geracoesLidas = new ArrayList<>();

            arquivo.carregarPokemon(pokemonsLidos);
            arquivo.carregarMovimento(movimentosLidos);
            arquivo.carregarGeracao(geracoesLidas);

            // 4. Exibindo no console para validar a leitura
            System.out.println("=== POKEMONS LIDOS DO CSV ===");
            for (Pokemon p : pokemonsLidos) {
                System.out.println(p.csvPokemon());
            }

            System.out.println("\n=== MOVIMENTOS LIDOS DO CSV ===");
            for (Movimento m : movimentosLidos) {
                System.out.println(m.csvMovimento());
            }

            System.out.println("\n=== GERACOES E JOGOS LIDOS DO CSV ===");
            for (Geracao g : geracoesLidas) {
                System.out.println("Geracao " + g.getGeracao() + " (" + g.getPlataforma() + ")");
                for (Jogo j : g.getJogos()) {
                    System.out.println("  - " + j.csvJogos());
                }
            }

        } catch (PokeEx e) {
            System.err.println("Erro de validacao (PokeEx): " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erro ao manipular arquivo: " + e.getMessage());
        }
    }
}