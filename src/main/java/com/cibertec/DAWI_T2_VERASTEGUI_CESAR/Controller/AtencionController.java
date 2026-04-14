package com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Controller;

import com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Dtos.AtencionDTO;
import com.cibertec.DAWI_T2_VERASTEGUI_CESAR.Service.AtencionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class AtencionController {

    private final AtencionService service;

    public AtencionController(AtencionService service) {
        this.service = service;
    }

    @GetMapping("/atenciones")
    public ResponseEntity<List<AtencionDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/atenciones/historial")
    public ResponseEntity<List<AtencionDTO>> historial(
            @RequestParam String nombrePaciente,
            @RequestParam String apellidoPaciente) {

        List<AtencionDTO> lista = service.historial(nombrePaciente, apellidoPaciente);

        if (lista.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(lista);
    }

    @PostMapping("/atenciones")
    public ResponseEntity<AtencionDTO> crear(
            @Valid @RequestBody AtencionDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.crear(dto));
    }

    @GetMapping("/atenciones/rango")
    public ResponseEntity<List<AtencionDTO>> rango(
            @RequestParam LocalDate fechaInicio,
            @RequestParam LocalDate fechaFin) {

        List<AtencionDTO> lista = service.rango(fechaInicio, fechaFin);

        if (lista.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(lista);
    }

    @PutMapping("/atenciones/{id}")
    public ResponseEntity<AtencionDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody AtencionDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.actualizar(id, dto));
    }

    @DeleteMapping("/atenciones/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
