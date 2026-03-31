package com.cibertec.daw1_t1.controller;

import com.cibertec.daw1_t1.model.Docente;
import com.cibertec.daw1_t1.repository.DocenteRepository;
import com.cibertec.daw1_t1.service.DocenteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.persistence.*;

import java.util.List;

@RestController
@RequestMapping("/docente")
@RequiredArgsConstructor
public class DocenteController {

    private final DocenteService docenteService;

    @GetMapping("/listar")
    public ResponseEntity<List<Docente>> listarDocentes() {
        return ResponseEntity.ok(docenteService.listarDocentes());
    }

    @GetMapping("/filtrar")

    public ResponseEntity<?> filtrarDocentes(@RequestParam("apellidos") String apellidos) {

        if (apellidos == null || apellidos.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("El parámetro 'apellidos' es obligatorio");
        }

        List<Docente> lista = docenteService.filtrarPorApellidos(apellidos.trim());

        if (lista.isEmpty()) {
            return ResponseEntity.status(404).body("No se encontraron docentes");
        }

        return ResponseEntity.ok(lista);
    }


    @PostMapping("/crear")
    public ResponseEntity<?> crearDocente(@Valid @RequestBody Docente docente,
                                          BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getAllErrors());
        }

        Docente guardado = docenteService.guardarDocente(docente);
        return ResponseEntity.ok(guardado);
    }

}

