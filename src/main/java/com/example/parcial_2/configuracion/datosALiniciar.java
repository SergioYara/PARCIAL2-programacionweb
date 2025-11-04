package com.example.parcial_2.configuracion;

import com.example.parcial_2.entidades.Roles;
import com.example.parcial_2.entidades.usuarios;
import com.example.parcial_2.Repos.RolesRepository;
import com.example.parcial_2.Repos.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class datosALiniciar implements CommandLineRunner {
    private final RolesRepository rol;
    private final UsuarioRepository u;
    private final PasswordEncoder passwordEncoder;

    public datosALiniciar(RolesRepository rol, UsuarioRepository u, PasswordEncoder passwordEncoder) {
        this.rol = rol;
        this.u = u;
        this.passwordEncoder = passwordEncoder;
    }
    @Override
    public void run(String... args) throws Exception {
        if (rol.count() == 0) {
            Roles rector = new Roles();
            rector.setNombre("ROLE_RECTOR");
            rol.save(rector);

            Roles docente = new Roles();
            docente.setNombre("ROLE_DOCENTE");
            rol.save(docente);

            Roles Estudiante = new Roles();
            Estudiante.setNombre("ROLE_ESTUDIANTE");
            rol.save(Estudiante);
        }

        if (u.count() == 0) {
            Roles rectorRole = rol.findByNombre("ROLE_RECTOR");
            Roles docenteRole = rol.findByNombre("ROLE_DOCENTE");
            Roles estudianteRole = rol.findByNombre("ROLE_ESTUDIANTE");

            usuarios rector = usuarios.builder()
                    .username("rector")
                    .roles(Set.of(rectorRole))
                    .password(passwordEncoder.encode("2468"))
                    .build();

            usuarios estudiante = usuarios.builder()
                    .username("estudiante1")
                    .roles(Set.of(estudianteRole))
                    .password(passwordEncoder.encode("1357"))
                    .build();

            usuarios docente = usuarios.builder()
                    .username("docente1")
                    .roles(Set.of(docenteRole))
                    .password(passwordEncoder.encode("123abc"))
                    .build();



            u.saveAll(Set.of(rector, estudiante, docente));
        }
    }
}
