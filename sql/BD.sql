DROP TABLE IF EXISTS Pokemon_Jogo CASCADE;
DROP TABLE IF EXISTS LearnSet CASCADE;
DROP TABLE IF EXISTS Jogo CASCADE;
DROP TABLE IF EXISTS Geracao CASCADE;
DROP TABLE IF EXISTS Movimento CASCADE;
DROP TABLE IF EXISTS Pokemon CASCADE;

------------------ TABELAS INDEPENDENTES ------------------

CREATE TABLE Pokemon (
    nome_pokemon VARCHAR(50) PRIMARY KEY,
    tipo1 VARCHAR(15) NOT NULL,
    tipo2 VARCHAR(15),
    hp INT NOT NULL,
    ataque INT NOT NULL,
    defesa INT NOT NULL,
    ataque_especial INT NOT NULL,
    defesa_especial INT NOT NULL,
    velocidade INT NOT NULL
);

CREATE TABLE Movimento (
    nome_movimento VARCHAR(50) PRIMARY KEY,
    tipo_movimento VARCHAR(15) NOT NULL,
    poder INT NOT NULL,
    precisao INT NOT NULL,
    descricao VARCHAR(255)
);

CREATE TABLE Geracao (
    id_gen INT PRIMARY KEY,
    plataforma VARCHAR(30) NOT NULL
);

CREATE TABLE Jogo (
    nome_jogo VARCHAR(50) PRIMARY KEY,
    regiao VARCHAR(15) NOT NULL,
    ano INT NOT NULL,
    id_gen INT NOT NULL,
    CONSTRAINT fk_geracao FOREIGN KEY (id_gen) REFERENCES Geracao(id_gen) ON DELETE CASCADE
);

------------------ RELACIONAMENTOS (N:N) ------------------

CREATE TABLE LearnSet (
    nome_pokemon VARCHAR(50) NOT NULL,
    nome_movimento VARCHAR(50) NOT NULL,
    PRIMARY KEY (nome_pokemon, nome_movimento),
    FOREIGN KEY (nome_pokemon) REFERENCES Pokemon(nome_pokemon) ON DELETE CASCADE,
    FOREIGN KEY (nome_movimento) REFERENCES Movimento(nome_movimento) ON DELETE CASCADE
);

CREATE TABLE Pokemon_Jogo (
    nome_pokemon VARCHAR(50) NOT NULL,
    nome_jogo VARCHAR(50) NOT NULL,
    PRIMARY KEY (nome_pokemon, nome_jogo),
    FOREIGN KEY (nome_pokemon) REFERENCES Pokemon(nome_pokemon) ON DELETE CASCADE,
    FOREIGN KEY (nome_jogo) REFERENCES Jogo(nome_jogo) ON DELETE CASCADE
);