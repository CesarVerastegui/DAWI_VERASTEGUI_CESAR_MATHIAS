package com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class AtencionDTO {

    private Long id;

    @NotBlank
    private String nombrePaciente;

    @NotBlank
    private String apellidoPaciente;

    @NotBlank
    private String nombreMedico;

    @NotBlank
    private String apellidoMedico;

    @NotNull
    private LocalDate fechaAtencion;

    private String referencia;
}