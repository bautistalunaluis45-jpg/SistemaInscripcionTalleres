/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.repository;

import java.util.ArrayList;
import java.util.List;
import model.domain.Alumno;
import model.domain.Taller;

/**
 *
 * @author luisb
 */
public interface ITallerRepository {
    public Taller getById(Long id);
    public List<Taller> getAll();
    public void add(Taller taller);
}
