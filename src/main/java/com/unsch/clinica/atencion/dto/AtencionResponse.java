package com.unsch.clinica.atencion.dto;

import com.unsch.clinica.atencion.EstadoAtencion;
import java.time.LocalDateTime;

public record AtencionResponse(Long id, LocalDateTime fecha, String motivo, EstadoAtencion estado,
                               Long pacienteId, String pacienteNombre,
                               Long medicoId, String medicoNombre) {}
