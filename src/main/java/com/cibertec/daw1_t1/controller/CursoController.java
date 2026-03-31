package com.cibertec.daw1_t1.controller;

import com.cibertec.daw1_t1.model.Curso;
import com.cibertec.daw1_t1.service.CursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/curso")
@RequiredArgsConstructor
public class CursoController {

    private final CursoService cursoService;

    @GetMapping("/listar")
    public ResponseEntity<List<Curso>> listarCursos() {
        return ResponseEntity.ok(cursoService.listarCursosZA());
    }

    @PutMapping("/actualizar/{id}")

    public ResponseEntity<?> actualizarCurso(@PathVariable Long id, @Valid @RequestBody Curso curso, BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getAllErrors());
        }

        Curso actualizado = cursoService.actualizarCurso(id, curso);

        if (actualizado == null) {
            return ResponseEntity.badRequest()
                    .body("El curso no existe, no se puede actualizar");
        }

        return ResponseEntity.ok(actualizado);
    }


    @PostMapping("/crear")
    public Object crearDocente(){
        return null;
    }
}
