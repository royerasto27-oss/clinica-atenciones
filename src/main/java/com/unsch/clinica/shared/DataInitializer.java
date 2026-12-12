package com.unsch.clinica.shared;

import com.unsch.clinica.atencion.Atencion;
import com.unsch.clinica.atencion.AtencionRepository;
import com.unsch.clinica.persona.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final PersonaRepository personas;
    private final UsuarioRepository usuarios;
    private final PacienteRepository pacientes;
    private final EmpleadoRepository empleados;
    private final EspecialidadRepository especialidades;
    private final AtencionRepository atenciones;
    private final PasswordEncoder encoder;

    public DataInitializer(PersonaRepository personas, UsuarioRepository usuarios,
                           PacienteRepository pacientes, EmpleadoRepository empleados,
                           EspecialidadRepository especialidades, AtencionRepository atenciones,
                           PasswordEncoder encoder) {
        this.personas = personas; this.usuarios = usuarios; this.pacientes = pacientes;
        this.empleados = empleados; this.especialidades = especialidades;
        this.atenciones = atenciones; this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        if (personas.count() > 0) return;

        Especialidad general = especialidades.save(new Especialidad("Medicina General"));
        especialidades.save(new Especialidad("Pediatría"));

        Persona pAdmin = personas.save(new Persona("Administrador", "admin@clinica.com"));
        usuarios.save(new Usuario("admin", encoder.encode("admin123"), pAdmin));
        empleados.save(new Empleado(pAdmin, RolEmpleado.ADMIN));

        Persona pMedico = personas.save(new Persona("Dr. Carlos Quispe", "medico@clinica.com"));
        usuarios.save(new Usuario("medico", encoder.encode("medico123"), pMedico));
        Empleado medico = new Empleado(pMedico, RolEmpleado.MEDICO);
        medico.getEspecialidades().add(general);
        medico = empleados.save(medico);

        Persona pPaciente = personas.save(new Persona("Ana Huamán", "paciente@clinica.com"));
        usuarios.save(new Usuario("paciente", encoder.encode("paciente123"), pPaciente));
        Paciente paciente = pacientes.save(new Paciente(pPaciente));

        atenciones.save(new Atencion(LocalDateTime.now().plusDays(3).withNano(0),
                "Control general", paciente, medico));
    }
}
