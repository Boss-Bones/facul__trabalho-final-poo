package src.service;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import src.model.Geracao;
import src.model.Learnset;
import src.model.Movimento;
import src.model.PokeEx;
import src.model.Pokemon;

import java.io.IOException;
import java.nio.file.Files;

// acho que isso pode ser classificado como uma dependência, pois a classe pega objetos de outras classes
// como argumento apenas, modifica e encerra, não guarda nada de outras classes como atributo
public class Arquivo {

    // atributos

    //Path pasta; // (finalmente coloquei como comentario, acho que não será necessario)
    Path nomearq; // talvez eu mudo de nome




    
    // -----------------------------------------------------------------------------
    // ---------------------------- SALVAR ARQUIVOS --------------------------------
    // -----------------------------------------------------------------------------

    public void salvarGeracao(List<Geracao> g) throws IOException{

        // pega a lista de gerações, e salva cada geração junto com suas listas de jogos em um arquivo.
        // cada geração terá um arquivo separado


        for(int i=0;i<g.size(); i++){
            // aqui cria um arquivo especifico pra geração atual da lista, pois a lista tem várias gerações
            this.nomearq = Path.of("geracao" + g.get(i).getGeracao() + ".csv");
            List<String> lista = new ArrayList<String>();

            // primeiro salva a geração (numero e plataforma) no primeiro indice da lista
            lista.add(g.get(i).csvGeracao());

            // ai na segunda linha em diante salva a lista de jogos dessa geraçao no arquivo
            for(int j=0;j<g.get(i).getJogos().size(); j++){
                lista.add(g.get(i).getJogos().get(j).csvJogos());
            }

            // com o primeiro indice com a linha da geração e os seguintes com os jogos, salvar no arquivo
            Files.write(nomearq, lista);

            /* EXEMPLO

            primeira linha
            1;game boy

            segunda linha em diante (de acordo com o tamanho da lista de jogos da geração)
            Pokemon Red;Kanto;1996
            Pokemon Blue;Kanto;1996

            obs. foi eu mesmo que fiz essa lógica (mesmo que esteja maluca) e esses comentários
            não foi IA
             */

        } // fim do for maior
        
    }




    // acho que não vai precisar disso
    /* 
    public void salvarJogos(List<Jogo> j, List<Geracao> g){
        this.nomearq = Path.of("jogos.csv");
        List<String> lista = new ArrayList<String>();

        for(int i=0; i<j.size(); i++){
            lista.add(j.get(i).csvJogos());
        }

        Files.write(nomearq, lista);
        // passo a lista completa pro write, não um indice de cada vez
    }*/



    public void salvarPokemon(List<Pokemon> p) throws IOException {
        this.nomearq = Path.of("pokemon.csv");

        List<String> lista = new ArrayList<>();

        // for mais hardcore
        for(Pokemon s : p){
            lista.add(s.csvPokemon());
        }

        Files.write(nomearq, lista);
    }






    public void salvarMovimento(List<Movimento> m) throws IOException {
        this.nomearq = Path.of("movimento.csv");

        List<String> lista = new ArrayList<>();

        // for hardcore
        for(Movimento s : m){
            lista.add(s.csvMovimento());
        }

        Files.write(nomearq, lista);
    }




    public void salvarLearnset(List<Learnset> l){
        // debater com joao fernando
    }



    // -----------------------------------------------------------------------------
    // ---------------------------- CARREGAR ARQUIVOS ------------------------------
    // -----------------------------------------------------------------------------
    public void carregarGeracao(ArrayList<Geracao> g) throws IOException, PokeEx {

        int ct=1;
        boolean ex = true;

        // while serve pra contar quantos arquivos de gerações existem
        while(ex){
            this.nomearq = Path.of("geracao" + ct + ".csv");

            // checar se a geração existe
            if(Files.exists(nomearq)){

                List<String> lista = Files.readAllLines(nomearq);

                String[] tmp = lista.get(0).split(";");
                g.add(new Geracao(Integer.parseInt(tmp[0]), tmp[1]));

                //lista de jogos dentro do objeto geração
                if(lista.size() > 1){
                    for(int i=1; i<lista.size(); i++){
                        String[] tmpj = lista.get(i).split(";");
                        //g.get(ct-1).getJogos().add(new Jogo(tmpj[0], tmpj[1], Integer.parseInt(tmpj[2])));
                        g.get(ct-1).addJogo(tmpj[0], tmpj[1], Integer.parseInt(tmpj[2]) );

                    }
                }

                ct++;
                // add o contador pra ver se existe a próxima geração

            } else {
                ex = false;
                // quando não existir mais arquivos (ou não existir nenhum, a função encerra)
            }
        }
        
    } // fim do método carregarGeracao



    public void carregarJogos(){
        // acho que não vai precisar
    }

    public void carregarPokemon(ArrayList<Pokemon> p) throws IOException, PokeEx { // nem sabia que podia fazer isso
        this.nomearq = Path.of("pokemon.csv");
        List<String> lista = Files.readAllLines(nomearq);

        for(String s : lista){
            String[] tmp = s.split(";");
            p.add(new Pokemon(tmp[0], tmp[1],  tmp[2],  Integer.parseInt(tmp[3]),  Integer.parseInt(tmp[4]),  Integer.parseInt(tmp[5]),  Integer.parseInt(tmp[6]),  Integer.parseInt(tmp[7]),  Integer.parseInt(tmp[8])));
        }


    }

    public void carregarMovimento(ArrayList<Movimento> m) throws IOException, PokeEx {
        this.nomearq = Path.of("movimento.csv");
        List<String> lista = Files.readAllLines(nomearq);

        for(String s : lista){
            String[] tmp = s.split(";");
            m.add(new Movimento(tmp[0], tmp[1], Integer.parseInt(tmp[2]), Integer.parseInt(tmp[3]), tmp[4]));
        }

        
    }

    //public void carregarLearnset(){
        //
    //}
}
