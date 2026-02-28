/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.domain.Taller;

/**
 *
 * @author luisb
 */
public class TallerRepository implements ITallerRepository {
    
    private final List<Taller> talleres = new ArrayList<>();

    @Override
    public Taller getById(Long id) {
        for(Taller t: talleres) {
            if(t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    }

    @Override
    public List<Taller> getAll() {
        return Collections.unmodifiableList(talleres);
    }

    @Override
    public void add(Taller taller) {
        talleres.add(taller);
    }
    
}
