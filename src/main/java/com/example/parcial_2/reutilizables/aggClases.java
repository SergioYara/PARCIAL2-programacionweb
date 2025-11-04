package com.example.parcial_2.reutilizables;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class aggClases
{


    @Size(max=30, message = "nombre de la clase supera los 30 caracteres")
    @NotBlank(message = "el nombre de la clase no puede estar vacio")
    private String nombre;


    @Size(max=100, message = "La descripcion supera los 100 caracteres")
    @NotBlank(message = "la descripcion no puede estar vacia")
    private String descripcion;

    private int salon;


    @NotNull(message = "la hora inicio no debe estar vacia")
    private LocalTime horaInicio;

    @NotNull(message = "la hota final no debe estar vacia")
    private LocalTime horaFin;


    @NotBlank(message = "debe poner algun docente")
    private String docente;
}
