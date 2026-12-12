package com.unsch.clinica.persona;

import jakarta.persistence.*;

@Entity
public class Persona {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nombre;
    @Column(nullable = false, unique = true)
    private String email;
    private boolean estado = true;

    protected Persona() {}
    public Persona(String nombre, String email) { this.nombre = nombre; this.email = email; }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public boolean isEstado() { return estado; }
}
