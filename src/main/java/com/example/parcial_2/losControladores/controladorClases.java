package com.example.parcial_2.losControladores;

import com.example.parcial_2.servicios.ClaseService;
import com.example.parcial_2.entidades.clases;
import com.example.parcial_2.Repos.ClasesRepository;
import com.example.parcial_2.reutilizables.aggClases;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;



@Controller

public class controladorClases {
    private final ClasesRepository clasesRepo;
    private final ClaseService clase;

    @Autowired
    public controladorClases(ClasesRepository clasesRepo, ClaseService clase) {
        this.clasesRepo = clasesRepo;
        this.clase = clase;
    }




    @GetMapping("/crear")
    public String mostrarCreacionClases(Model model) {
        model.addAttribute("aggclases", new aggClases());
        return "crear";
    }
    @DeleteMapping("/eliminar/{id}")
    public String eliminarClase(@PathVariable Long id, RedirectAttributes redirectAttributes) {

        try {
            clasesRepo.deleteById(id);
            redirectAttributes.addFlashAttribute("mensaje", "clase eliminada correctamente");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar la clase");
        }
        return "redirect:/clases";
    }




    @PostMapping("/crear")
    public String crearClase(@ModelAttribute("aggclases") aggClases aggclases, RedirectAttributes redirectAttributes) {

        try {
            if(aggclases.getHoraFin().isBefore(aggclases.getHoraInicio()) || aggclases.getHoraFin().equals(aggclases.getHoraInicio())) {
                redirectAttributes.addFlashAttribute("error","la hora final debe ser despues de la de inicio");
                return "redirect:/crear";
            }

            clases nuevaclases = clases.builder()
                    .nombre(aggclases.getNombre())
                    .salon(aggclases.getSalon())
                    .docente(aggclases.getDocente())
                    .descripcion(aggclases.getDescripcion())
                    .horaInicio(aggclases.getHoraInicio())
                    .horaFin(aggclases.getHoraFin())
                    .build();

            clase.save(nuevaclases);
            redirectAttributes.addFlashAttribute("mensaje","clase creada correctamente");
            return "redirect:/home";

        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("mensaje","Error al crear la clase");
            return "redirect:/clases/crear";

        }

    }


    @GetMapping("/clases")
    public String clases(Model model, Authentication authentication) {
        List<clases> clases;

        if(authentication != null && authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_DOCENTE"))) {

            clases = clase.findClasesByDocente(authentication.getName());
            model.addAttribute("clases", clases);

        } else{
            clases = clasesRepo.findAll();
            model.addAttribute("clases", clases);

        }
        return "clases";

    }


}
