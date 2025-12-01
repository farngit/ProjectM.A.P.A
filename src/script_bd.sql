-- criação do banco de dados
CREATE DATABASE sistema_veiculos;
USE sistema_veiculos;

-- tabela forma base (Veiculo)
CREATE TABLE Veiculo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    placa VARCHAR(10) NOT NULL,
    ano INT NOT NULL
);

-- tabela do Caminhao (herda de Veiculo)
CREATE TABLE Caminhao (
    id INT PRIMARY KEY,
    eixos INT NOT NULL,
    FOREIGN KEY (id) REFERENCES Veiculo(id)
);

-- tabela do Onibus (herda de Veiculo)
CREATE TABLE Onibus (
    id INT PRIMARY KEY,
    assentos INT NOT NULL,
    FOREIGN KEY (id) REFERENCES Veiculo(id)
);
