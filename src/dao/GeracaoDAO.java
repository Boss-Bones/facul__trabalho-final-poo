package src.dao;

import src.model.Geracao;
import src.model.Jogo;
import src.model.PokeEx;

public class GeracaoDAO 
{
    
    public void inserirGeracao()
    
    public void removerGeracao()
    
    public void listarTodos() // vai listar todos os jogos e suas respectivas gerações
    // o jogo pode estar uma geração
    
    public void inserirJogo(String n, String r, int a) throws PokeEx{
        
        jogos.add(new Jogo(n,r,a));
    }

    public void removerJogo(String n){
        for(int i=0; i<jogos.size(); i++){
            if(jogos.get(i).getNome().equalsIgnoreCase(n)){
                jogos.remove(i);
                return;
                // passivel de mudança
            }
        }

        System.out.println("Jogo nao encontrado!");
    }

}
