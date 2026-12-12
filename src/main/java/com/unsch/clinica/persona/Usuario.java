package com.unsch.clinica.persona;

import jakarta.persistence.*;

@Entity
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String usuario;
    @Column(nullable = false)
    private String contrasena;
    @ManyToOne(optional = false)
    @JoinColumn(name = "persona_id")
    private Persona persona;

    protected Usuario() {}
    public Usuario(String usuario, String contrasena, Persona persona) {
        this.usuario = usuario; this.contrasena = contrasena; this.persona = persona;
    }

    public Long getId() { return id; }
    public String getUsuario() { return usuario; }
    public String getContrasena() { return contrasena; }
    public Persona getPersona() { return persona; }
}
