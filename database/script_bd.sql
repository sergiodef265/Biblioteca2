-- ============================================================================
-- Base de Dados: Biblioteca Escolar (UFCD 0791)
-- Ficheiro: database/script_bd.sql
-- Motor: InnoDB (necessário para suportar chaves estrangeiras no MySQL)
-- ============================================================================

-- Cria a base de dados se ainda não existir
CREATE DATABASE IF NOT EXISTS biblioteca_escolar
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- Seleciona a base de dados para criar as tabelas
USE biblioteca_escolar;

-- Apaga tabelas antigas caso o script seja reimportado (primeiro a tabela com chaves estrangeiras)
DROP TABLE IF EXISTS emprestimos;
DROP TABLE IF EXISTS livros;
DROP TABLE IF EXISTS leitores;

-- ============================================================================
-- TABELA 1 (Módulo A - Aluno A): leitores
-- ============================================================================
CREATE TABLE leitores (
    id_leitor INT AUTO_INCREMENT PRIMARY KEY,   -- Chave primária automática
    nome VARCHAR(100) NOT NULL,                 -- Nome do leitor
    email VARCHAR(100) NOT NULL UNIQUE,         -- Email (não pode repetir)
    telefone VARCHAR(20) NOT NULL,              -- Telefone de contacto
    turma VARCHAR(30) NOT NULL                  -- Turma ou cargo (ex.: 12º TSI, Docente)
) ENGINE=InnoDB;

-- ============================================================================
-- TABELA 2 (Módulo B - Aluno B): livros
-- ============================================================================
CREATE TABLE livros (
    id_livro INT AUTO_INCREMENT PRIMARY KEY,    -- Chave primária automática
    titulo VARCHAR(150) NOT NULL,               -- Título do livro
    autor VARCHAR(100) NOT NULL,                -- Autor do livro
    isbn VARCHAR(25) NOT NULL UNIQUE,           -- Código ISBN (não pode repetir)
    categoria VARCHAR(50) NOT NULL,             -- Categoria (ex.: Informática, Literatura)
    quantidade INT NOT NULL DEFAULT 1           -- Número de exemplares na biblioteca
) ENGINE=InnoDB;

-- ============================================================================
-- TABELA 3 (Módulo C - Aluno C): emprestimos
-- Tabela relacional que liga um leitor a um livro através de chaves estrangeiras
-- ============================================================================
CREATE TABLE emprestimos (
    id_emprestimo INT AUTO_INCREMENT PRIMARY KEY, -- Chave primária automática
    id_leitor INT NOT NULL,                       -- Chave estrangeira -> tabela leitores
    id_livro INT NOT NULL,                        -- Chave estrangeira -> tabela livros
    data_emprestimo DATE NOT NULL,                -- Data em que o livro foi requisitado
    data_devolucao DATE NULL,                     -- Data de devolução (NULL enquanto não devolvido)
    estado VARCHAR(20) NOT NULL DEFAULT 'Emprestado', -- 'Emprestado' ou 'Devolvido'

    -- Definição das chaves estrangeiras (integridade referencial)
    FOREIGN KEY (id_leitor) REFERENCES leitores(id_leitor),
    FOREIGN KEY (id_livro) REFERENCES livros(id_livro)
) ENGINE=InnoDB;

-- ============================================================================
-- DADOS INICIAIS DE TESTE
-- ============================================================================

INSERT INTO leitores (nome, email, telefone, turma) VALUES
('Ana Silva',     'ana.silva@aevale.pt',     '912345678', '12º TSI'),
('Bruno Costa',   'bruno.costa@aevale.pt',   '923456789', '12º TSI'),
('Carla Ferreira','carla.ferreira@aevale.pt','934567890', '11º TSI'),
('Diogo Santos',  'diogo.santos@aevale.pt',  '961234567', '10º A');

INSERT INTO livros (titulo, autor, isbn, categoria, quantidade) VALUES
('Os Maias',                   'Eça de Queirós',   '978-972-0-04956-1', 'Literatura', 4),
('Memorial do Convento',       'José Saramago',    '978-972-0-04671-3', 'Literatura', 3),
('Programação em Java',        'F. Mário Martins', '978-972-722-851-5', 'Informática', 2),
('Bases de Dados Relacionais', 'Luís Damas',       '978-972-722-799-0', 'Informática', 3);

INSERT INTO emprestimos (id_leitor, id_livro, data_emprestimo, data_devolucao, estado) VALUES
(1, 1, '2026-03-01', NULL,         'Emprestado'),
(2, 3, '2026-03-05', NULL,         'Emprestado'),
(3, 2, '2026-02-10', '2026-02-22', 'Devolvido');
