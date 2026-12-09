package src.dao;

import src.model.Geracao;
import src.model.Jogo;
import src.model.PokeEx;

public class GeracaoDAO 
{
    
    public void inserirGeracao(){}
    
    public void removerGeracao(){}
    
    public void listarTodos(){} // vai listar todos os jogos e suas respectivas gerações
    // o jogo pode estar em uma geração

    public void inserirJogo(String n, String r, int a) throws PokeEx{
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

    public String csvGeracao(){
        return this.geracao.toString() + ";" + this.plataforma;
    }


}
