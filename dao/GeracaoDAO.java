package dao;

import model.Geracao;
import model.Jogo;
import model.PokeEx;

public class GeracaoDAO 
{
    public void adicionarJogo(String n, String r, int a) throws PokeEx{
        
        jogos.add(new Jogo(n,r,a));
    }

    public void inserirGeracao()

    public void listarTodos()

    public void listarJogo()
    {
        for(int i=0; i<jogos.size(); i++){
            System.out.println((i+1) + " - " + jogos.get(i));
        }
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
