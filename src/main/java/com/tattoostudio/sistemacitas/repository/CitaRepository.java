package com.tattoostudio.sistemacitas.repository;

import com.tattoostudio.sistemacitas.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Integer> {
    List<Cita> findByUsuarioId(Integer usuarioId);
    List<Cita> findByProfesionalId(Integer profesionalId);
}
