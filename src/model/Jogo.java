package src.model;

public class Jogo {

    // atributos -----------------------------------------------------
    private String nome;
    private String regiao;
    private int ano; // talvez date
    // int mesmo, nao vou exportar 2 classes e fazer um monte de #¨&%% só pra colocar 1 numero

    // ---------------- CONSTRUTOR -----------------
    Jogo(String n, String r, int a) throws PokeEx{
        if(a < 1996 || a > 2026){
            throw new PokeEx("Pokemon existe entre 1996 e a data atual");
        }

        this.nome = n;
        this.regiao = r;
        this.ano = a;
    }

    // ---------------- GETTERS --------------------
    public String getNome(){
        return this.nome;
    }

    public String getRegiao() {
        return regiao;
    }

    public int getAno() {
        return ano;
    }

    
    // -------------------- MÉTODOS ------------------
    // tudo string pra salvar no arquivo
    public String csvJogos(){
        return this.nome + ";" + this.regiao + ";" + this.ano;
    }

}

