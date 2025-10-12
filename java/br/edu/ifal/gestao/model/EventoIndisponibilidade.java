package br.edu.ifal.gestao.model;

import java.sql.Timestamp;

public class EventoIndisponibilidade {
    private int id;
    private int servicoId;
    private String causa;
    private String impacto;
    private int duracao;
    private String status;
    private Timestamp dataOcorrencia;

    public EventoIndisponibilidade() {}

    public EventoIndisponibilidade(int id, int servicoId, String causa, String impacto, int duracao, String status, Timestamp dataOcorrencia) {
        this.id = id;
        this.servicoId = servicoId;
        this.causa = causa;
        this.impacto = impacto;
        this.duracao = duracao;
        this.status = status;
        this.dataOcorrencia = dataOcorrencia;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getServicoId() { return servicoId; }
    public void setServicoId(int servicoId) { this.servicoId = servicoId; }

    public String getCausa() { return causa; }
    public void setCausa(String causa) { this.causa = causa; }

    public String getImpacto() { return impacto; }
    public void setImpacto(String impacto) { this.impacto = impacto; }

    public int getDuracao() { return duracao; }
    public void setDuracao(int duracao) { this.duracao = duracao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Timestamp getDataOcorrencia() { return dataOcorrencia; }
    public void setDataOcorrencia(Timestamp dataOcorrencia) { this.dataOcorrencia = dataOcorrencia; }
}
