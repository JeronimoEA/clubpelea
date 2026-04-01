package com.eia.clubenanos.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Pelea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "peleador1_id")
    private Peleador peleador1;

    @ManyToOne
    @JoinColumn(name = "peleador2_id")
    private Peleador peleador2;

    @ManyToOne
    @JoinColumn(name = "ganador_id")
    private Peleador ganador;

    private LocalDate fecha;
    private String descripcion;

    public Pelea() {
    }

    public Long getId() {
        return id;
    }

    public Peleador getPeleador1() {
        return peleador1;
    }

    public void setPeleador1(Peleador peleador1) {
        this.peleador1 = peleador1;
    }

    public Peleador getPeleador2() {
        return peleador2;
    }

    public void setPeleador2(Peleador peleador2) {
        this.peleador2 = peleador2;
    }

    public Peleador getGanador() {
        return ganador;
    }

    public void setGanador(Peleador ganador) {
        this.ganador = ganador;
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