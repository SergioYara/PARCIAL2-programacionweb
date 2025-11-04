package com.example.parcial_2.Repos;

import com.example.parcial_2.entidades.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RolesRepository extends JpaRepository<Roles, Long> {
    public Roles findByNombre(String nombre);
}
