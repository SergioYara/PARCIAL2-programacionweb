package com.example.parcial_2.entidades;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="usuarios")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class usuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String apellido;

    private String username;

    private String Rol;

    private String password;

    private String email;

    private String telefono;

    private String direccion;

    @ManyToMany(fetch = FetchType.EAGER)
    private Set<Roles> roles = new HashSet<Roles>();
}
