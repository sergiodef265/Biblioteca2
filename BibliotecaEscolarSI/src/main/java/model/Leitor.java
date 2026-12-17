package model;

/**
 * Classe de entidade (Model) que representa um Leitor da biblioteca.
 * Pertence ao Módulo A (branch feature/modulo-a - Aluno A).
 *
 * Conceitos de POO usados:
 * - Encapsulamento: atributos privados (private)
 * - Construtores: vazio, sem ID (para inserir) e completo (para listar/editar)
 * - Métodos get e set: para ler e alterar os atributos em segurança
 */
public class Leitor {

    // Atributos privados (correspondem às colunas da tabela 'leitores')
    private int idLeitor;
    private String nome;
    private String email;
    private String telefone;
    private String turma;

    // Construtor vazio
    public Leitor() {
    }

    // Construtor sem ID (usado ao inserir, pois o MySQL cria o ID automaticamente)
    public Leitor(String nome, String email, String telefone, String turma) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.turma = turma;
    }

    // Construtor completo (usado ao listar da BD ou ao atualizar)
    public Leitor(int idLeitor, String nome, String email, String telefone, String turma) {
        this.idLeitor = idLeitor;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.turma = turma;
    }

    // Métodos GET e SET para aceder e modificar cada atributo privado

    public int getIdLeitor() {
        return idLeitor;
    }

    public void setIdLeitor(int idLeitor) {
        this.idLeitor = idLeitor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getTurma() {
        return turma;
    }

    public void setTurma(String turma) {
        this.turma = turma;
    }

    // Representação em texto do objeto Leitor
    @Override
    public String toString() {
        return idLeitor + " - " + nome;
    }
}
