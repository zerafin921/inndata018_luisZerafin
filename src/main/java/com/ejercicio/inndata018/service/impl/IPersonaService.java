package com.ejercicio.inndata018.service.impl;



import com.ejercicio.inndata018.entity.Departamento;
import com.ejercicio.inndata018.entity.Persona;
import com.ejercicio.inndata018.model.PersonaDto;

import java.util.List;
import java.util.Optional;

public interface IPersonaService {

    public List<PersonaDto> readAll();
   // public List<Persona> readAll();
    public Optional<Persona> readById(Integer id);
    public Persona create(Persona persona);
    public Persona update(Persona persona);
    public String updateById(Integer id, Persona persona);
    public String delete(Integer id);

    //Metodos personalizados por medio de palabras claves de JpaRepository
    public List<Persona> findByEdad (Integer edad);
    public List<Persona> findByActivoTrue(Boolean activo);
   // public List<Persona> NombreAndEdad(String nombre,Integer edad);
}
