package com.cibertec.daw1_t1.service;

import com.cibertec.daw1_t1.model.Docente;
import com.cibertec.daw1_t1.repository.DocenteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocenteService {
    private final DocenteRepository docenteRepository;


    public List<Docente> listarDocentes() {
        return docenteRepository.findAll();
    }

    public List<Docente> filtrarPorApellidos(String apellidos) {
        return docenteRepository.findByApellidosStartingWithIgnoreCase(apellidos);
    }

    public Docente guardarDocente(Docente docente) {
        return docenteRepository.save(docente);
    }

    public void eliminarDocente(Long id) {
        docenteRepository.deleteById(id);
    }

}
