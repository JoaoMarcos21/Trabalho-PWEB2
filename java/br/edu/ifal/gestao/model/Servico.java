package br.edu.ifal.gestao.model;

public class Servico {
    private int id;
    private String nome;
    private String tipo;
    private String status;
    private String responsavel;

    public Servico() {}

    public Servico(int id, String nome, String tipo, String status, String responsavel) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.status = status;
        this.responsavel = responsavel;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
}
