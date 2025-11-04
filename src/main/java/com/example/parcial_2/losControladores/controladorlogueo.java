package com.example.parcial_2.losControladores;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class controladorlogueo {

    @GetMapping("/login")
    public String login() {

        return "sesion";
    }
}
