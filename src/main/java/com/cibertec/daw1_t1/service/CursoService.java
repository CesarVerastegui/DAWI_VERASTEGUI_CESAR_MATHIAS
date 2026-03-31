package com.cibertec.daw1_t1.service;

import com.cibertec.daw1_t1.model.Curso;
import com.cibertec.daw1_t1.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;

    public List<Curso> listarCursosZA() {
        return cursoRepository.findAllByOrderByNombreDesc();
    }

    public Curso actualizarCurso(Long id, Curso curso) {
        if (!cursoRepository.existsById(id)) {
            return null; // el controller decidirá el 400
        }
        curso.setId(id);
        return cursoRepository.save(curso);
    }

}
