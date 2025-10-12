package br.edu.ifal.gestao.model;

import java.sql.Timestamp;

public class PeriodoAtividade {
    private int id;
    private int servicoId;
    private Timestamp inicio;
    private Timestamp fim;
    private String tipo;

    public PeriodoAtividade() {}

    public PeriodoAtividade(int id, int servicoId, Timestamp inicio, Timestamp fim, String tipo) {
        this.id = id;
        this.servicoId = servicoId;
        this.inicio = inicio;
        this.fim = fim;
        this.tipo = tipo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getServicoId() { return servicoId; }
    public void setServicoId(int servicoId) { this.servicoId = servicoId; }

    public Timestamp getInicio() { return inicio; }
    public void setInicio(Timestamp inicio) { this.inicio = inicio; }

    public Timestamp getFim() { return fim; }
    public void setFim(Timestamp fim) { this.fim = fim; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}
