package com.tattoostudio.sistemacitas.repository;

import com.tattoostudio.sistemacitas.model.Profesional;
import com.tattoostudio.sistemacitas.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfesionalRepository extends JpaRepository<Profesional, Integer> {
    Optional<Profesional> findByUsuario(Usuario usuario);
    boolean existsByUsuarioId(Integer usuarioId);
}
