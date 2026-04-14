package com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Mappers;
import com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Dtos.AtencionDTO;
import com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Mappers.AtencionMapper;
import com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Model.Atencion;
import org.springframework.stereotype.Component;

@Component
public class AtencionMapper {

    // Entity -> DTO
    public AtencionDTO toDTO(Atencion entity) {
        if (entity == null) {
            return null;
        }

        AtencionDTO dto = new AtencionDTO();
        dto.setId(entity.getId());
        dto.setNombrePaciente(entity.getNombrePaciente());
        dto.setApellidoPaciente(entity.getApellidoPaciente());
        dto.setNombreMedico(entity.getNombreMedico());
        dto.setApellidoMedico(entity.getApellidoMedico());
        dto.setFechaAtencion(entity.getFechaAtencion());
        dto.setReferencia(entity.getReferencia());

        return dto;
    }

    // DTO -> Entity
    public Atencion toEntity(AtencionDTO dto) {
        if (dto == null) {
            return null;
        }

        Atencion entity = new Atencion();
        entity.setNombrePaciente(dto.getNombrePaciente());
        entity.setApellidoPaciente(dto.getApellidoPaciente());
        entity.setNombreMedico(dto.getNombreMedico());
        entity.setApellidoMedico(dto.getApellidoMedico());
        entity.setFechaAtencion(dto.getFechaAtencion());
        entity.setReferencia(dto.getReferencia());

        return entity;
    }
}