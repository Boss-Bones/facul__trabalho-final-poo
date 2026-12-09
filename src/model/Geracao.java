package src.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Geracao {

    // atributos -----------------------------------------------------
    private Integer geracao;
    private String plataforma;
    private List<Jogo> jogos;

    // metodos -------------------------------------------------------


    // ------------ CONSTRUTOR -----------------
    public Geracao(Integer g, String plt) throws PokeEx{
        
        if(g < 1 || g > 10){
            throw new PokeEx("Geracao deve estar entre 1 e 10");
        }

        this.geracao = g;
        this.plataforma = plt;

        jogos = new ArrayList<Jogo>();
        // nao inclui jogos aqui, só cria os jogos com uma lista vazia
        // foi eu mesmo que fiz esse comentario
    }

    // faltou add jogos


    // -------------------- GETTERS -----------------
    public Integer getGeracao() {
        return geracao;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public List<Jogo> getJogos() {
        return Collections.unmodifiableList(jogos);
        // eu pesquisei, só pra fazer essa coisa simples tem que importar MAIS UMA CLASSE
        // isso é pra ninguém poder modificar a lista de jogos acessando ela diretamente
    }

    // -------------------- MÉTODOS ------------------
    // tudo string pra salvar no arquivo
    public String csvGeracao(){
        return this.geracao.toString() + ";" + this.plataforma;
    }

    public void addJogo(String n, String r, int a) throws PokeEx{
        this.jogos.add(new Jogo(n,r,a));
    }



    public boolean removerJogo(String nome) {
        for(int i = 0; i < jogos.size(); i++) {
            if(jogos.get(i).getNome().equalsIgnoreCase(nome)) {
                jogos.remove(i);
                return true;
            }
        }
        return false;
    }

} // fim da classe