# Biblioteca Escolar – O nosso SI
Unidade: Linguagens de Programação – Agrupamento de Escolas de Vale d'Este

## Grupo
| Aluno  | Nº | Username GitHub | Módulo / Branch                    |
|--------|----|-----------------|------------------------------------|
| Sérgio | 23 | @sergiodef265     | Leitores (feature/modulo-a)        |
| Daniel | 05 | @DanielPereira142009          | Livros (feature/modulo-b)          |
| Nome 3 | 00 | @user3          | Empréstimos (feature/modulo-c)     |

## Como executar
1. Importar `database/script_bd.sql` no MySQL (ex.: phpMyAdmin do XAMPP ou MySQL Workbench).
2. Ajustar utilizador/palavra-passe em `src/main/java/conexao/ConexaoBD.java` (predefinido: `root` sem palavra-passe `""`).
3. Abrir o projeto no Apache NetBeans (`File > Open Project`) e executar (`F6`).

## Notas
- Projeto Java with Maven criado para Apache NetBeans com conector `mysql-connector-j` (versão `8.4.0`) configurado no `pom.xml`.
- Versão alvo de Java: JDK 17 (funciona em JDK 17, 21 e superiores).
- Base de Dados: MySQL / MariaDB (XAMPP) com motor `InnoDB` e chaves estrangeiras.
- Palavra-passe de teste local na BD: vazia (`""`), utilizador `root`.
