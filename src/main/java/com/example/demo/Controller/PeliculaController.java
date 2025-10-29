package com.example.demo.Controller;

import java.util.List;

import com.example.demo.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.Pelicula;
import com.example.demo.repository.PersonRepository;

@RestController
@RequestMapping("/api")
public class PeliculaController {

    @Autowired
    private PeliculaRepository peliculaRepository;

    @GetMapping("/peliculas")
    public List<Pelicula> findAll() {
        return peliculaRepository.findAll();
    }

    @GetMapping("/peliculas/{id}")
    public Pelicula findById(@PathVariable Long id) {
        return peliculaRepository.findById(id).get();
    }

}