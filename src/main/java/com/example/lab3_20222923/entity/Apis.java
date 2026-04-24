package com.example.lab3_20222923.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "apis")
public class Apis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable=false)
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;

    @Column(name = "version", nullable = false, length = 20)
    private String version;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fecharegistro;

    @Column(name = "estado", nullable = false, length = 20)
    private String estado;


    @ManyToOne
    @JoinColumn(name = "equipo_id", nullable = false)
    private Equipos equipos;


}
