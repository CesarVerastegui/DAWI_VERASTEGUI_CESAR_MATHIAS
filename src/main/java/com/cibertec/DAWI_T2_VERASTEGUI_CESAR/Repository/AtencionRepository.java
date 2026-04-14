package com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Repository;

import com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Model.Atencion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AtencionRepository extends JpaRepository<Atencion, Long> {

    List<Atencion>
    findByNombrePacienteAndApellidoPacienteOrderByFechaAtencionDesc(
            String nombrePaciente,
            String apellidoPaciente
    );

    List<Atencion>
    findByFechaAtencionBetween(LocalDate fechaInicio, LocalDate fechaFin);
}
