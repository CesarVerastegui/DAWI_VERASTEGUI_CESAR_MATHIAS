package com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "atencion")
public class Atencion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombrePaciente;

    @Column(nullable = false)
    private String apellidoPaciente;

    @Column(nullable = false)
    private String nombreMedico;

    @Column(nullable = false)
    private String apellidoMedico;

    @Column(nullable = false)
    private LocalDate fechaAtencion;

    private String referencia;

}
