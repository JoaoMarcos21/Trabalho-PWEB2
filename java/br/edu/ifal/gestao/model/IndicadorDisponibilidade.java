package br.edu.ifal.gestao.model;

import java.sql.Date;

public class IndicadorDisponibilidade {
    private int id;
    private int servicoId;
    private String tipo;
    private double valor;
    private double meta;
    private Date periodoInicio;
    private Date periodoFim;

    public IndicadorDisponibilidade() {}

    public IndicadorDisponibilidade(int id, int servicoId, String tipo, double valor, double meta, Date periodoInicio, Date periodoFim) {
        this.id = id;
        this.servicoId = servicoId;
        this.tipo = tipo;
        this.valor = valor;
        this.meta = meta;
        this.periodoInicio = periodoInicio;
        this.periodoFim = periodoFim;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getServicoId() { return servicoId; }
    public void setServicoId(int servicoId) { this.servicoId = servicoId; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public double getMeta() { return meta; }
    public void setMeta(double meta) { this.meta = meta; }

    public Date getPeriodoInicio() { return periodoInicio; }
    public void setPeriodoInicio(Date periodoInicio) { this.periodoInicio = periodoInicio; }

    public Date getPeriodoFim() { return periodoFim; }
    public void setPeriodoFim(Date periodoFim) { this.periodoFim = periodoFim; }
}
