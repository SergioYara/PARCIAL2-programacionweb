package com.example.parcial_2.Repos;

import com.example.parcial_2.entidades.usuarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository <usuarios, Long> {
    Optional<usuarios> findByUsername(String username);
}
