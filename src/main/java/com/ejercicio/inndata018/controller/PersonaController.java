package com.ejercicio.inndata018.controller;


import com.ejercicio.inndata018.entity.Departamento;
import com.ejercicio.inndata018.entity.Persona;
import com.ejercicio.inndata018.model.PersonaDto;
import com.ejercicio.inndata018.service.impl.PersonaService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
public class PersonaController {
    @Autowired
    PersonaService personaService;
    @GetMapping("/personas")
    public List<PersonaDto> readAll(){
        return personaService.readAll();
    }

    @GetMapping("/personas/{id}")
    public Optional<Persona> readById(@PathVariable Integer id){
        return personaService.readById(id);
    }

    // Cuando el metodo es para crear se usa POSTMAPPING
    @PostMapping("/persona")
    public Persona create(@RequestBody Persona persona){
        return personaService.create(persona);
    }
    @PutMapping("/personas")
    public Persona update(@RequestBody Persona persona){
        return personaService.update(persona);
    }

    @PutMapping("/personas/{id}")
    public String updateById(@PathVariable Integer id, @RequestBody Persona persona){
        return personaService.updateById(id,persona);
    }

    @DeleteMapping("/personas")
    public String delete(@PathParam("id") Integer id){
        return personaService.delete(id);
    }

    @GetMapping("/personasEdad")
    public List<Persona> findByEdad(@PathParam("edad") Integer edad){
        return personaService.findByEdad(edad);
    }

    @GetMapping("/personasactivo")
    public List<Persona> findByActivoTrue(@PathParam("activo") Boolean activo){
        return personaService.findByActivoTrue(activo);
    }
/*
    @GetMapping("/departamentos/queryprecio")
    public List<Departamento> m2AndPrecio(@PathParam("m2") Integer m2,@PathParam("precio") Double precio){
        return departamentoService.m2AndPrecio(m2,precio);
    }*/
}
