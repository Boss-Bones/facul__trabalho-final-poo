DROP TABLE Pokemon;
DROP TABLE Movimento;
DROP TABLE Jogo;
DROP TABLE Geracao;
DROP TABLE LearnSet;
DROP TABLE Pokemon_Jogo;

------------------TABELAS INDEPENDENTES------------------

CREATE TABLE Pokemon
(
    nome_pokemon VARCHAR(50) NOT NULL,
    tipo1 VARCHAR(15) NOT NULL,
    tipo2 VARCHAR(15),
    hp INT NOT NULL,
    ataque INT NOT NULL,
    defesa INT NOT NULL,
    ataque_especial INT NOT NULL,
    defesa_especial INT NOT NULL,
    velocidade INT NOT NULL,

    PRIMARY KEY (nome_pokemon)
);

CREATE TABLE Movimento
(
    nome_movimento VARCHAR(50) NOT NULL,
    tipo_movimento VARCHAR(15) NOT NULL,
    poder INT NOT NULL,
    precisao INT NOT NULL,

    PRIMARY KEY (nome_movimento)
);

CREATE TABLE Geracao
(
    id_gen SERIAL PRIMARY KEY,
    plataforma VARCHAR(30) NOT NULL
);

CREATE TABLE Jogo
(
    nome_jogo VARCHAR(50) NOT NULL,
    regiao VARCHAR(15) NOT NULL,
    ano INT NOT NULL,

    id_gen INT NOT NULL,
    CONSTRAINT fk_geracao FOREIGN KEY (id_gen) REFERENCES Geracao(id_gen),
    PRIMARY KEY (nome_jogo)
);

------------------RELACIONAMENTOS------------------

CREATE TABLE LearnSet
(
    nome_pokemon VARCHAR(50) NOT NULL,
    nome_movimento VARCHAR(30) NOT NULL,

    FOREIGN KEY (nome_pokemon) REFERENCES Pokemon(nome_pokemon),
    FOREIGN KEY (nome_movimento) REFERENCES Movimento(nome_movimento),
    PRIMARY KEY(nome_pokemon, nome_movimento)
);

CREATE TABLE Pokemon_Jogo
(
    nome_pokemon VARCHAR(50) NOT NULL,
    nome_jogo VARCHAR(30) NOT NULL,

    FOREIGN KEY (nome_pokemon) REFERENCES Pokemon(nome_pokemon),
    FOREIGN KEY (nome_jogo) REFERENCES Jogo(nome_jogo),
    PRIMARY KEY (nome_pokemon, nome_jogo)
);