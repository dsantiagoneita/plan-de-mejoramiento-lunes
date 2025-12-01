package com.tattoostudio.sistemacitas.service;

import com.tattoostudio.sistemacitas.model.Profesional;
import com.tattoostudio.sistemacitas.repository.ProfesionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesionalService {

    @Autowired
    private ProfesionalRepository profesionalRepository;

    public List<Profesional> findAll() {
        return profesionalRepository.findAll();
    }

    public Optional<Profesional> findById(Integer id) {
        return profesionalRepository.findById(id);
    }

    public Profesional save(Profesional profesional) {
        return profesionalRepository.save(profesional);
    }

    public void deleteById(Integer id) {
        profesionalRepository.deleteById(id);
    }

    public boolean isUsuarioAsignado(Integer usuarioId, Integer profesionalId) {
        // Verificar si el usuario ya está asignado a otro profesional
        Optional<Profesional> existente = profesionalRepository.findAll().stream()
                .filter(p -> p.getUsuario() != null && p.getUsuario().getId().equals(usuarioId))
                .filter(p -> profesionalId == null || !p.getId().equals(profesionalId))
                .findFirst();
        return existente.isPresent();
    }
}
