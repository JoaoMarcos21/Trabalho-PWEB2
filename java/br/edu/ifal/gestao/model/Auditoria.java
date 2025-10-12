package br.edu.ifal.gestao.model;

import java.sql.Timestamp;

public class Auditoria {
    private int id;
    private int servicoId;
    private Timestamp dataConsulta;
    private String filtroAplicado;
    private String resultado;

    public Auditoria() {}

    public Auditoria(int id, int servicoId, Timestamp dataConsulta, String filtroAplicado, String resultado) {
        this.id = id;
        this.servicoId = servicoId;
        this.dataConsulta = dataConsulta;
        this.filtroAplicado = filtroAplicado;
        this.resultado = resultado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getServicoId() { return servicoId; }
    public void setServicoId(int servicoId) { this.servicoId = servicoId; }

    public Timestamp getDataConsulta() { return dataConsulta; }
    public void setDataConsulta(Timestamp dataConsulta) { this.dataConsulta = dataConsulta; }

    public String getFiltroAplicado() { return filtroAplicado; }
    public void setFiltroAplicado(String filtroAplicado) { this.filtroAplicado = filtroAplicado; }

    public String getResultado() { return resultado; }
    public void setResultado(String resultado) { this.resultado = resultado; }
}
