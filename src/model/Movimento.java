package src.model;

public class Movimento {

    // atributos -------------------------------------------------------
    private String nome;
    private String tipo;
    private int poder;
    private int precisao;
    private String descricao;


    // metodos ---------------------------------------------------------

    public Movimento(String n, String t, int pwr, int acc, String d) throws PokeEx{
        if(pwr < 10  || pwr > 300){
            throw new PokeEx("Poder deve ser entre 10 e 300");
        } else if( acc < 30 || acc > 100){
            throw new PokeEx("Precisao deve ser entre 30 e 100");
        }
        
        this.nome = n;
        this.tipo = t;
        this.poder = pwr;
        this.precisao = acc;
        this.descricao = d;
    }


    // getters e setters (vscode gerou automatico)

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getPoder() { return poder; }
    public void setPoder(int poder) 
    {
        if (poder < 10 || poder > 300)
        {
            this.poder = 0;
        }
        else
        {
            this.poder = poder;
        }
    }

    public int getPrecisao() { return precisao; }
    public void setPrecisao(int precisao) 
    { 
        if (precisao < 30 || precisao > 100) 
        {
            this.precisao = 0;   
        }
        else
        {
            this.precisao = precisao;
        }
    }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    // -------------------- MÉTODOS ------------------
    // tudo string pra salvar no arquivo
    public String csvMovimento(){
        return this.nome + ";" + this.tipo + ";" + this.poder + ";" + this.precisao + ";" + this.descricao;
    }


    
}
