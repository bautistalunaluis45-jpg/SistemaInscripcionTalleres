/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.domain.Alumno;
import model.domain.Taller;

/**
 *
 * @author luisb
 */
public class AlumnoRepository implements IAlumnoRepository {
    
    private final List<Alumno> alumnos = new ArrayList<>();

    @Override
    public Alumno getById(Long id) {
        for(Alumno a: alumnos) {
            if(a.getId().equals(id)) {
                return a;
            }
        }
        return null;
    }

    @Override
    public List<Alumno> getAll() {
        return Collections.unmodifiableList(alumnos);
    }

    @Override
    public void add(Alumno alumno) {
        alumnos.add(alumno);
    }
    
}
