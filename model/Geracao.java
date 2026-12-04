import java.util.ArrayList;
import java.util.List;

public class Geracao {

    // atributos -----------------------------------------------------
    private int geracao;
    private String plataforma;
    private List<Jogo> jogos;

    // metodos -------------------------------------------------------


    // ------------ CONSTRUTOR -----------------
    public Geracao(int g, String plt) throws PokeEx{
        
        if(g < 1 || g > 4){
            throw new PokeEx("Geracao deve estar entre 1 e 4");
        }

        this.geracao = g;
        this.plataforma = plt;

        jogos = new ArrayList<Jogo>();
        // nao inclui jogos aqui, só cria os jogos com uma lista vazia
        // foi eu mesmo que fiz esse comentario
    }


    // -------------------- GETTERS -----------------
    public int getGeracao() {
        return geracao;
    }

    public List<Jogo> getJogos() {
        return jogos;
    }
}