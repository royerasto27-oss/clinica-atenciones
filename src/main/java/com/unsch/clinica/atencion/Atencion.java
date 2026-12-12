package com.unsch.clinica.atencion;

import com.unsch.clinica.persona.Empleado;
import com.unsch.clinica.persona.Paciente;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "atencion")
public class Atencion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private LocalDateTime fecha;
    @Column(nullable = false)
    private String motivo;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "empleado_id")
    private Empleado empleado;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoAtencion estado = EstadoAtencion.PROGRAMADA;

    protected Atencion() {}
    public Atencion(LocalDateTime fecha, String motivo, Paciente paciente, Empleado empleado) {
        this.fecha = fecha; this.motivo = motivo; this.paciente = paciente; this.empleado = empleado;
    }

    public Long getId() { return id; }
    public LocalDateTime getFecha() { return fecha; }
    public String getMotivo() { return motivo; }
    public Paciente getPaciente() { return paciente; }
    public Empleado getEmpleado() { return empleado; }
    public EstadoAtencion getEstado() { return estado; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
    public void setEstado(EstadoAtencion estado) { this.estado = estado; }
}
