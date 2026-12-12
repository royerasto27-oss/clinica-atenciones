package com.unsch.clinica.persona;

import jakarta.persistence.*;

@Entity
public class Especialidad {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nombre;
    private boolean estado = true;

    protected Especialidad() {}
    public Especialidad(String nombre) { this.nombre = nombre; }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
}
