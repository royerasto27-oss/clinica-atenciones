package com.unsch.clinica.persona;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Empleado {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(optional = false)
    @JoinColumn(name = "persona_id", unique = true)
    private Persona persona;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RolEmpleado rol;
    private boolean estado = true;

    @ManyToMany
    @JoinTable(name = "medico_especialidad",
            joinColumns = @JoinColumn(name = "empleado_id"),
            inverseJoinColumns = @JoinColumn(name = "especialidad_id"))
    private Set<Especialidad> especialidades = new HashSet<>();

    protected Empleado() {}
    public Empleado(Persona persona, RolEmpleado rol) { this.persona = persona; this.rol = rol; }

    public Long getId() { return id; }
    public Persona getPersona() { return persona; }
    public RolEmpleado getRol() { return rol; }
    public Set<Especialidad> getEspecialidades() { return especialidades; }
}
