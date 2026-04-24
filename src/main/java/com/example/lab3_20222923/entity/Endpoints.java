package com.example.lab3_20222923.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "endpoints")

public class Endpoints {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable=false)
    private Integer id;

    @Column(name = "ruta", nullable = false)
    private String ruta;

    @Column(name = "metodo_http", nullable = false, length = 10)
    private String metodohttp;

    @Column(name = "descripcion")
    private Date fecharegistro;


    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMetodohttp() {
        return metodohttp;
    }

    public void setMetodohttp(String metodohttp) {
        this.metodohttp = metodohttp;
    }

    public Date getFecharegistro() {
        return fecharegistro;
    }

    public void setFecharegistro(Date fecharegistro) {
        this.fecharegistro = fecharegistro;
    }

    public Apis getApis() {
        return apis;
    }

    public void setApis(Apis apis) {
        this.apis = apis;
    }

    @ManyToOne
    @JoinColumn(name = "api_id", nullable = false)
    private Apis apis;
}
