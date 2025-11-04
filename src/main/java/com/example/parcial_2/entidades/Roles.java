package com.example.parcial_2.entidades;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="roles")
@Data

public class Roles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

}
