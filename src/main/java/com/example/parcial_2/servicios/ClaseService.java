package com.example.parcial_2.servicios;

import com.example.parcial_2.entidades.clases;
import com.example.parcial_2.Repos.ClasesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClaseService {

    @Autowired
    private final ClasesRepository clasesRepo;
    public ClaseService(ClasesRepository clasesRepo) {
        this.clasesRepo = clasesRepo;
    }

    public clases save(clases clases) {
        return clasesRepo.save(clases);
    }

    public boolean claseDocente(String username,Long id){
        clases clases = clasesRepo.findById(id).orElse(null);
        if(clases==null){
            return false;

        }
        return clases.getDocente().equals(username);
    }

    public List<clases> findClasesByDocente(String username){
        return clasesRepo.findByDocente(username);
    }
}
