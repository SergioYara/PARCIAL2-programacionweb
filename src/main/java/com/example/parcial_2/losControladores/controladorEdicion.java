package com.example.parcial_2.losControladores;

import com.example.parcial_2.entidades.clases;
import com.example.parcial_2.Repos.ClasesRepository;
import com.example.parcial_2.reutilizables.aggClases;
import com.example.parcial_2.servicios.ClaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/clases")
public class controladorEdicion {

    private final ClasesRepository clasesRepo;
    private final ClaseService clase;

    @Autowired
    public controladorEdicion(ClasesRepository clasesRepo, ClaseService clase) {
        this.clasesRepo = clasesRepo;
        this.clase = clase;
    }

    @GetMapping("/editar/{id}")
    public String mostrarEditar(@PathVariable Long id, RedirectAttributes redirectAttributes, Model model){
        try {
            clases clase = clasesRepo.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("La clase no fue encontradaa"));

            aggClases verEditar = aggClases.builder()
                    .nombre(clase.getNombre())
                    .descripcion(clase.getDescripcion())
                    .salon(clase.getSalon())
                    .horaInicio(clase.getHoraInicio())
                    .horaFin(clase.getHoraFin())
                    .docente(clase.getDocente())
                    .build();

            model.addAttribute("aggClases", verEditar);
            model.addAttribute("claseId", id);

            return "/editar";
        }catch (Exception e){
            redirectAttributes.addFlashAttribute("error","Error al cargar la clase");
            return "error";

        }

    }

    @PostMapping("/editar/{id}")
    public String editarClases(@PathVariable Long id, @ModelAttribute aggClases aggclases, RedirectAttributes redirectAttributes, Authentication authentication) {
        try {
            clases clases = clasesRepo.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("La clase no fue encontradaa"));


            if(authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_DOCENTE"))) {
                clases.setHoraInicio(aggclases.getHoraInicio());
                clases.setHoraFin(aggclases.getHoraFin());
            }else{
                clases.setNombre(aggclases.getNombre());
                clases.setSalon(aggclases.getSalon());
                clases.setDocente(aggclases.getDocente());
                clases.setDescripcion(aggclases.getDescripcion());
                clases.setHoraInicio(aggclases.getHoraInicio());
                clases.setHoraFin(aggclases.getHoraFin());
            }
            clase.save(clases);
            redirectAttributes.addFlashAttribute("mensaje","La clase se edito correctamente");
            return "redirect:/clases";
        }catch (Exception e){
            redirectAttributes.addFlashAttribute("mensaje","no se pudo editar la clase");
            return "redirect:/clases/editar/" + id;
        }
    }
}
