-- Banco: doacoes (PostgreSQL)
-- Para recriar do zero: crie o banco "doacoes" e rode este script nele.

CREATE TABLE doador (
	cpf VARCHAR(11) PRIMARY KEY,
	nome VARCHAR(100) NOT NULL,
	email VARCHAR(100) UNIQUE NOT NULL,
	senha VARCHAR(50) NOT NULL,
	telefone VARCHAR(11) NOT NULL,
	endereco VARCHAR(200)
);

CREATE TABLE instituicao (
	cnpj VARCHAR(14) PRIMARY KEY,
	nome VARCHAR(50) NOT NULL,
	email VARCHAR(100) UNIQUE NOT NULL,
	senha VARCHAR(50) NOT NULL,
	telefone VARCHAR(11) NOT NULL,
	endereco VARCHAR(200)
);

CREATE TABLE campanha (
	id_campanha VARCHAR(50) PRIMARY KEY,
	titulo VARCHAR(50) NOT NULL,
	descricao VARCHAR(500) NOT NULL,
	meta_valor NUMERIC(12,2) NOT NULL,
	situacao VARCHAR(50) NOT NULL,
	data_inicio DATE NOT NULL DEFAULT CURRENT_DATE,
	cnpj_instituicao VARCHAR(14) NOT NULL,
	FOREIGN KEY(cnpj_instituicao) REFERENCES instituicao(cnpj)
);

CREATE TABLE doacao(
	id_doacao VARCHAR(50) PRIMARY KEY,
	valor NUMERIC(12,2) NOT NULL,
	data_doacao DATE NOT NULL DEFAULT CURRENT_DATE,
	descricao VARCHAR(500),
	cpf_doador VARCHAR(11) NOT NULL,
	id_campanha VARCHAR(50) NOT NULL,
	FOREIGN KEY (cpf_doador) REFERENCES doador(cpf),
	FOREIGN KEY (id_campanha) REFERENCES campanha(id_campanha)
);
