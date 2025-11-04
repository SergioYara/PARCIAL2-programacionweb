package com.example.parcial_2.Repos;

import com.example.parcial_2.entidades.clases;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClasesRepository extends JpaRepository<clases, Long> {
    List<clases> findByDocente(String docente);
}
