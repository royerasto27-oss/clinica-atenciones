package com.unsch.clinica.atencion.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record AtencionRequest(
        @NotNull(message = "La fecha es obligatoria")
        @Future(message = "La fecha debe ser futura")
        LocalDateTime fecha,
        @NotBlank(message = "El motivo es obligatorio")
        @Size(max = 255, message = "El motivo no puede superar 255 caracteres")
        String motivo,
        @NotNull(message = "El paciente es obligatorio") Long pacienteId,
        @NotNull(message = "El médico es obligatorio") Long empleadoId) {}
