package br.edu.ifal.gestao.model;

import java.sql.Date;

public class AcaoCorretiva {
    private int id;
    private int eventoId;
    private String tipo;
    private String responsavel;
    private Date prazo;
    private String status;

    public AcaoCorretiva() {}

    public AcaoCorretiva(int id, int eventoId, String tipo, String responsavel, Date prazo, String status) {
        this.id = id;
        this.eventoId = eventoId;
        this.tipo = tipo;
        this.responsavel = responsavel;
        this.prazo = prazo;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getEventoId() { return eventoId; }
    public void setEventoId(int eventoId) { this.eventoId = eventoId; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }

    public Date getPrazo() { return prazo; }
    public void setPrazo(Date prazo) { this.prazo = prazo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
