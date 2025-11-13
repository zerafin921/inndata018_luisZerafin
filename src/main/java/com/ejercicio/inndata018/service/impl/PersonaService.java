package com.ejercicio.inndata018.service.impl;



import com.ejercicio.inndata018.entity.Departamento;
import com.ejercicio.inndata018.entity.Persona;
import com.ejercicio.inndata018.model.PersonaDto;
import com.ejercicio.inndata018.repository.PersonaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PersonaService implements IPersonaService {
    @Autowired
    PersonaRepository personaRepository;
    @Override
    public List<PersonaDto> readAll() {
        List<Persona> listaDePersonas=personaRepository.findAll();
        List<PersonaDto> listaFinal= listaDePersonas.stream().map(
                        persona -> {
                            PersonaDto personaDto=new PersonaDto(persona.getId(),persona.getNombre(), persona.getEdad(),
                                    persona.getIdDepartamento().getId());
                            return personaDto;

                        })
                .toList();
        return listaFinal;
    }


    @Override
    public Optional<Persona> readById(Integer id) {
        return personaRepository.findById(id);
    }

    @Override
    public Persona create(Persona persona) {
        return personaRepository.save(persona);
    }

    @Override
    public Persona update(Persona persona) {
        return personaRepository.save(persona);
    }

    @Override
    public String updateById(Integer id, Persona persona) {
        Optional<Persona> persona1= personaRepository.findById(id);

        if(persona1.isPresent()){
            Persona personaModificado= persona1.get();
            //Modificar solo los atributos que se deben modificar, m2 y precio
            try {
                personaModificado.setNombre(persona.getNombre());
                personaModificado.setDireccion(persona.getDireccion());
                personaModificado.setEdad(persona.getEdad());
                personaRepository.save(personaModificado);
                return ("Persona actualizado");
            } catch (Exception e) {
                return "Tienes que modificar todos los campos excepto el id";
            }
        }else{
            return "No esta ese departamento";
        }
    }

    @Override
    public String delete(Integer id) {
        Optional<Persona> persona= personaRepository.findById(id);
        if(persona.isPresent()) {
            Persona persona1= persona.get();
            persona1.setActivo(false);
            personaRepository.save(persona1);
            return "El departamento ha sido borrado";
        }else{
            return "No hay tal departamento";
        }
    }

    @Override
    public List<Persona> findByEdad(Integer edad) {
        return personaRepository.findByEdadGreaterThan(edad);
    }

    @Override
    public List<Persona> findByActivoTrue(Boolean activo) {
        return personaRepository.findByActivoTrue(activo);

    }
/*
    @Override
    public List<Departamento> m2AndPrecio(Integer m2, Double precio) {
        return departamentoRepository.m2AndPrecio(m2,precio);
    } */
}
