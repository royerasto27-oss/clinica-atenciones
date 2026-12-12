package com.unsch.clinica.atencion.dto;

import com.unsch.clinica.atencion.EstadoAtencion;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record AtencionUpdateRequest(
        @NotNull(message = "La fecha es obligatoria") LocalDateTime fecha,
        @NotBlank(message = "El motivo es obligatorio")
        @Size(max = 255, message = "El motivo no puede superar 255 caracteres")
        String motivo,
        @NotNull(message = "El estado es obligatorio") EstadoAtencion estado) {}
