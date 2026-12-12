package com.unsch.clinica.atencion;

import com.unsch.clinica.atencion.dto.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/atenciones")
public class AtencionController {

    private final AtencionService service;

    public AtencionController(AtencionService service) { this.service = service; }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public PagedModel<AtencionResponse> listar(@PageableDefault(size = 10, sort = "fecha") Pageable pageable) {
        return new PagedModel<>(service.listar(pageable));
    }

    @GetMapping("/mias")
    @PreAuthorize("hasRole('PACIENTE')")
    public List<AtencionResponse> mias(Authentication auth) {
        return service.listarMias(auth.getName());
    }

    @GetMapping("/por-fecha")
    @PreAuthorize("hasAnyRole('ADMIN','MEDICO')")
    public List<AtencionResponse> porFecha(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return service.porFecha(fecha);
    }

    @GetMapping("/por-medico/{medicoId}")
    @PreAuthorize("hasAnyRole('ADMIN','MEDICO')")
    public List<AtencionResponse> porMedico(@PathVariable Long medicoId) {
        return service.porMedico(medicoId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','MEDICO')")
    public AtencionResponse crear(@Valid @RequestBody AtencionRequest request) {
        return service.crear(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MEDICO')")
    public AtencionResponse actualizar(@PathVariable Long id,
                                       @Valid @RequestBody AtencionUpdateRequest request) {
        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
