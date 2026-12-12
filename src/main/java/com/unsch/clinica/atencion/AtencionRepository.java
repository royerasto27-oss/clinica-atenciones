package com.unsch.clinica.atencion;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface AtencionRepository extends JpaRepository<Atencion, Long> {

    @Query("select a from Atencion a where a.paciente.persona.id = :personaId order by a.fecha desc")
    List<Atencion> buscarPorPersonaPaciente(@Param("personaId") Long personaId);

    @Query("select a from Atencion a where a.fecha >= :desde and a.fecha < :hasta order by a.fecha")
    List<Atencion> buscarPorRangoFecha(@Param("desde") LocalDateTime desde,
                                       @Param("hasta") LocalDateTime hasta);

    @Query("select a from Atencion a where a.empleado.id = :medicoId order by a.fecha")
    List<Atencion> buscarPorMedico(@Param("medicoId") Long medicoId);

    boolean existsByEmpleadoIdAndFecha(Long empleadoId, LocalDateTime fecha);

    boolean existsByEmpleadoIdAndFechaAndIdNot(Long empleadoId, LocalDateTime fecha, Long id);
}
