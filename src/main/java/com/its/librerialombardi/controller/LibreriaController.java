package com.its.librerialombardi.controller;

import com.its.librerialombardi.entity.Libro;
import com.its.librerialombardi.service.LibreriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/studenti")
public class LibreriaController {
    @Autowired
    public LibreriaService LibreriaService;

    @GetMapping("/bliblioteca")
    public List<Libro> getAll(){
        return LibreriaService.getAll();
    }

    @PostMapping("/salva-libro")
    public String create(@RequestBody Libro Libro){
        return LibreriaService.create(Libro);

    }
}
