package src.model;

public class Pokemon {


    // atributos -----------------------------------------------------
    private String nome;
    private String tipo1;
    private String tipo2;

    // por enquanto assim tá mais estiloso
    private int hp;
    private int attack;
    private int defense;
    private int special_attack;
    private int special_defense;
    private int speed;

    // metodos -------------------------------------------------------

    public Pokemon(String n, String t1, String t2, int h, int a, int d, int sa, int sd, int sp) throws PokeEx{

        // exceçoes

        if(h < 1 || h > 255) throw new PokeEx("Hp Base Stat deve estar entre 1 e 255");
        else if(attack < 1 || attack > 255) throw new PokeEx("Attack Base Stat deve estar entre 1 e 255");
        else if(defense < 1 || defense > 255) throw new PokeEx("Defense Base Stat deve estar entre 1 e 255");
        else if(special_attack < 1 || special_attack > 255) throw new PokeEx("Special Attack Base Stat deve estar entre 1 e 255");
        else if(special_defense < 1 || special_defense > 255) throw new PokeEx("Special Defense Base Stat deve estar entre 1 e 255");
        else if(speed < 1 || speed > 255) throw new PokeEx("Speed Base Stat deve estar entre 1 e 255");

        this.nome = n;
        this.tipo1 = t1;
        this.tipo2 = t2;
        this.hp = h;
        this.attack = a;
        this.defense = d;
        this.special_attack = sa;
        this.special_defense = sd;
        this.speed = sp;
    }


    // getters e setters (vscode gerou automatico)

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTipo1() { return tipo1; }
    public void setTipo(String tipo1) { this.tipo1 = tipo1; }

    public String getTipo2() { return tipo2; }
    public void setTipo2(String tipo2) { this.tipo2 = tipo2; }
    
    public int getHp() { return hp; }
    public void setHp(int hp) 
    { 
        if(hp < 1 || hp > 255)
        {
            this.hp = 0;
        }
        else
        {
            this.hp = hp;
        }
    }

    public int getAttack() { return attack; }
    public void setAttack(int attack) 
    { 
        if(attack < 1 || attack > 255)
        {
            this.attack = 0;
        }
        else
        {
            this.attack = attack;
        }
    }

    public int getDefense() { return defense; }
    public void setDefense(int defense) 
    { 
        if(defense < 1 || defense > 255)
        {
            this.defense = 0;
        }
        else
        {
            this.defense = defense;
        }
    }

    public int getSpecial_attack() { return special_attack; }
    public void setSpecial_attack(int special_attack) 
    { 
        if(special_attack < 1 || special_attack > 255)
        {
            this.special_attack = 0;
        }
        else
        {
            this.special_attack = special_attack;
        }
    }

    public int getSpecial_defense() { return special_defense; }
    public void setSpecial_defense(int special_defense)
    { 
        if(special_defense < 1 || special_defense > 255)
        {
            this.special_defense = 0;
        }
        else
        {
            this.special_defense = special_defense;
        }
    }

    public int getSpeed() { return speed; }
    public void setSpeed(int speed) 
    { 
        if(speed < 1 || speed > 255)
        {
            this.speed = 0;
        }
        else
        {
            this.speed = speed;
        }
    }


    // -------------------- MÉTODOS ------------------
    // tudo string pra salvar no arquivo
    public String csvPokemon(){
        return this.nome + ";" + this.tipo1 + ";" + this.tipo2 + ";" + this.hp + ";" + this.attack + ";"
        + this.defense + ";" + this.special_attack + ";" + this.special_defense + ";" + this.speed;
    }
}
