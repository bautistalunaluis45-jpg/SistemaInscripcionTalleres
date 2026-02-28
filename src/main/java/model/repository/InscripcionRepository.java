/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.domain.Alumno;
import model.domain.Inscripcion;
import model.domain.Taller;

/**
 *
 * @author luisb
 */
public class InscripcionRepository implements IInscripcionRepository{
    
    private final List<Inscripcion> inscripciones = new ArrayList<>();

    @Override
    public List<Inscripcion> getByAlumno(Alumno alumno) {
        ArrayList<Inscripcion> inscripcionesAlumno = new ArrayList<>();
        for(Inscripcion i: inscripciones) {
            if (i.getAlumno().getId().equals(alumno.getId())) {
                inscripcionesAlumno.add(i);
            }
        }
        return Collections.unmodifiableList(inscripcionesAlumno);
    }

    @Override
    public void addInscripcion(Inscripcion inscripcion) {
        inscripciones.add(inscripcion);
    }

    @Override
    public int getCantidadInscripciones(Taller taller) {
        int contador = 0;
        for(Inscripcion i: inscripciones) {
            if(i.getTaller().getId().equals(taller.getId())) {
                contador++;
            }
        }
        return contador;
    }
}
