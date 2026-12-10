package src.model;

public class Jogo {

    // atributos -----------------------------------------------------
    private String nome;
    private String regiao;
    private int ano; // talvez date
    // int mesmo, nao vou exportar 2 classes e fazer um monte de #¨&%% só pra colocar 1 numero

    // ---------------- CONSTRUTOR -----------------
    public Jogo(String n, String r, int a) throws PokeEx{
        if(a < 1996 || a > 2026){
            throw new PokeEx("Pokemon existe entre 1996 e a data atual"); // data inválida
        }

        this.nome = n;
        this.regiao = r;
        this.ano = a;
    }

    // ---------------- GETTERS --------------------
    public String getNome(){ return this.nome; }
    public void setNome(String nome){ this.nome = nome; }

    public String getRegiao() { return regiao; }
    public void setRegiao(String regiao) { this.regiao = regiao; }

    public int getAno() { return ano; }
    public void setAno(int ano)
    {
        if (ano < 1996 || ano > 2026) {
            this.ano = 0;
        }
        else
        {
            this.ano = ano;
        }
    }
    
    // -------------------- MÉTODOS ------------------
    public String csvJogos(){
        return this.nome + ";" + this.regiao + ";" + this.ano;
    }

    @Override
    public String toString()
    {
        return String.format("Nome do Jogo: %s | Região: %s | Ano de Lançamento: %d", nome, regiao, ano);
    }
}

