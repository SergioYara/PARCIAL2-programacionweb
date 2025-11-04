package com.example.parcial_2.losControladores;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class controladorInicio {

    @GetMapping("/home")
    public String home() {
        return "inicio";
    }

}

