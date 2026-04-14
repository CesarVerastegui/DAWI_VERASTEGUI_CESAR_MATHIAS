package com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Service;

import com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Dtos.AtencionDTO;

import java.time.LocalDate;
import java.util.List;


public interface AtencionService {


    List<AtencionDTO> listar();

    List<AtencionDTO> historial(String nombrePaciente, String apellidoPaciente);

    AtencionDTO crear(AtencionDTO dto);

    List<AtencionDTO> rango(LocalDate fechaInicio, LocalDate fechaFin);

    AtencionDTO actualizar(Long id, AtencionDTO dto);

    void eliminar(Long id);

}
