/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.repository;

import java.util.ArrayList;
import java.util.List;
import model.domain.Alumno;

/**
 *
 * @author luisb
 */
public interface IAlumnoRepository {
    public Alumno getById(Long id);
    public List<Alumno> getAll();
    public void add(Alumno alumno);
    
}
