package com.eia.clubenanos.dto;

import java.time.LocalDate;

public class PeleaRequest {

    private Long peleador1Id;
    private Long peleador2Id;
    private Long ganadorId;
    private LocalDate fecha;
    private String descripcion;

    public PeleaRequest() {
    }

    public Long getPeleador1Id() {
        return peleador1Id;
    }

    public void setPeleador1Id(Long peleador1Id) {
        this.peleador1Id = peleador1Id;
    }

    public Long getPeleador2Id() {
        return peleador2Id;
    }

    public void setPeleador2Id(Long peleador2Id) {
        this.peleador2Id = peleador2Id;
    }

    public Long getGanadorId() {
        return ganadorId;
    }

    public void setGanadorId(Long ganadorId) {
        this.ganadorId = ganadorId;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}