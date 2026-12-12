package com.unsch.clinica.atencion;

import com.unsch.clinica.atencion.dto.*;
import com.unsch.clinica.persona.*;
import com.unsch.clinica.shared.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class AtencionService {

    private final AtencionRepository atenciones;
    private final PacienteRepository pacientes;
    private final EmpleadoRepository empleados;
    private final UsuarioRepository usuarios;

    public AtencionService(AtencionRepository atenciones, PacienteRepository pacientes,
                           EmpleadoRepository empleados, UsuarioRepository usuarios) {
        this.atenciones = atenciones; this.pacientes = pacientes;
        this.empleados = empleados; this.usuarios = usuarios;
    }

    public Page<AtencionResponse> listar(Pageable pageable) {
        return atenciones.findAll(pageable).map(this::aRespuesta);
    }

    public List<AtencionResponse> listarMias(String nombreUsuario) {
        Usuario u = usuarios.findByUsuario(nombreUsuario)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));
        return atenciones.buscarPorPersonaPaciente(u.getPersona().getId())
                .stream().map(this::aRespuesta).toList();
    }

    public List<AtencionResponse> porFecha(LocalDate fecha) {
        return atenciones.buscarPorRangoFecha(fecha.atStartOfDay(), fecha.plusDays(1).atStartOfDay())
                .stream().map(this::aRespuesta).toList();
    }

    public List<AtencionResponse> porMedico(Long medicoId) {
        return atenciones.buscarPorMedico(medicoId).stream().map(this::aRespuesta).toList();
    }

    @Transactional
    public AtencionResponse crear(AtencionRequest r) {
        Paciente paciente = pacientes.findById(r.pacienteId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Paciente no encontrado: " + r.pacienteId()));
        Empleado medico = empleados.findById(r.empleadoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Empleado no encontrado: " + r.empleadoId()));
        if (medico.getRol() != RolEmpleado.MEDICO) {
            throw new ReglaNegocioException("El empleado indicado no es médico");
        }
        if (atenciones.existsByEmpleadoIdAndFecha(medico.getId(), r.fecha())) {
            throw new MedicoNoDisponibleException("El médico ya tiene una atención en esa fecha y hora");
        }
        Atencion a = atenciones.save(new Atencion(r.fecha(), r.motivo(), paciente, medico));
        return aRespuesta(a);
    }

    @Transactional
    public AtencionResponse actualizar(Long id, AtencionUpdateRequest r) {
        Atencion a = buscar(id);
        if (a.getEstado() != EstadoAtencion.PROGRAMADA) {
            throw new ReglaNegocioException("La atención ya fue cerrada y no se puede modificar");
        }
        if (atenciones.existsByEmpleadoIdAndFechaAndIdNot(a.getEmpleado().getId(), r.fecha(), id)) {
            throw new MedicoNoDisponibleException("El médico ya tiene una atención en esa fecha y hora");
        }
        a.setFecha(r.fecha());
        a.setMotivo(r.motivo());
        a.setEstado(r.estado());
        return aRespuesta(a);
    }

    @Transactional
    public void eliminar(Long id) {
        atenciones.delete(buscar(id));
    }

    private Atencion buscar(Long id) {
        return atenciones.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Atención no encontrada: " + id));
    }

    private AtencionResponse aRespuesta(Atencion a) {
        return new AtencionResponse(a.getId(), a.getFecha(), a.getMotivo(), a.getEstado(),
                a.getPaciente().getId(), a.getPaciente().getPersona().getNombre(),
                a.getEmpleado().getId(), a.getEmpleado().getPersona().getNombre());
    }
}
