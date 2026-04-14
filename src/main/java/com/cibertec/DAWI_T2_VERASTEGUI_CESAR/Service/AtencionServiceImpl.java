package com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Service;

import com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Dtos.AtencionDTO;
import com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Mappers.AtencionMapper;
import com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Model.Atencion;
import com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Repository.AtencionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AtencionServiceImpl implements AtencionService {

    private final AtencionRepository repository;
    private final AtencionMapper mapper;

    public AtencionServiceImpl(AtencionRepository repository, AtencionMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<AtencionDTO> listar() {
        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<AtencionDTO> historial(String nombrePaciente, String apellidoPaciente) {
        return repository
                .findByNombrePacienteAndApellidoPacienteOrderByFechaAtencionDesc(
                        nombrePaciente, apellidoPaciente)
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AtencionDTO crear(AtencionDTO dto) {
        Atencion atencion = mapper.toEntity(dto);
        return mapper.toDTO(repository.save(atencion));
    }

    @Override
    public List<AtencionDTO> rango(LocalDate fechaInicio, LocalDate fechaFin) {
        return repository.findByFechaAtencionBetween(fechaInicio, fechaFin)
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AtencionDTO actualizar(Long id, AtencionDTO dto) {
        Atencion atencion = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("ID no existe"));

        atencion.setNombrePaciente(dto.getNombrePaciente());
        atencion.setApellidoPaciente(dto.getApellidoPaciente());
        atencion.setNombreMedico(dto.getNombreMedico());
        atencion.setApellidoMedico(dto.getApellidoMedico());
        atencion.setFechaAtencion(dto.getFechaAtencion());
        atencion.setReferencia(dto.getReferencia());

        return mapper.toDTO(repository.save(atencion));
    }

    @Override
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Atención no encontrada"
            );
        }
        repository.deleteById(id);
    }

}