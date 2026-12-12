package com.unsch.clinica.persona;

import jakarta.persistence.*;

@Entity
public class Paciente {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(optional = false)
    @JoinColumn(name = "persona_id", unique = true)
    private Persona persona;
    private String rol = "PACIENTE";
    private boolean estado = true;

    protected Paciente() {}
    public Paciente(Persona persona) { this.persona = persona; }

    public Long getId() { return id; }
    public Persona getPersona() { return persona; }
}
