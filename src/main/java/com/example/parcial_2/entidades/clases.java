package com.example.parcial_2.entidades;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalTime;

@Entity
@Table(name="clases")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class clases {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 30, nullable = false)
    @Size(max=30, message = "Supera los 30 caracteres!!")
    @NotBlank(message = "esta vacio!!")
    private String nombre;

    @Column(length = 100, nullable = false)
    @Size(max=100, message = "Suupera los 100 caracteres!!")
    @NotBlank(message = "esta vacia!!")
    private String descripcion;

    private int salon;

    @Column(nullable = false)
    @NotNull(message = "la hora inicio esta vacia")
    private LocalTime horaInicio;

    @Column(nullable = false)
    @NotNull(message = "la hora final esta vacia")
    private LocalTime horaFin;

    @Column(nullable = false)
    @NotBlank(message = "debe haber algun algun docente")
    private String docente;

}
