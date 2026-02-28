/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.domain;

import model.domain.Inscripcion;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 *
 * @author luisb
 */
public class Taller {
    
    private Long id;
    private String nombre;
    private String nombreInstructor;
    private int capacidadMax;
    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFinal;
    private ArrayList<Inscripcion> inscripciones;
    private String descripcion;

    public Taller() {
    }

    public Taller(Long id,
              String nombre,
              String nombreInstructor,
              int capacidadMax,
              LocalDateTime fechaHoraInicio,
              LocalDateTime fechaHoraFinal, String descripcion) {

        this.id = id;
        this.nombre = nombre;
        this.nombreInstructor = nombreInstructor;
        this.capacidadMax = capacidadMax;
        this.fechaHoraInicio = fechaHoraInicio;
        this.fechaHoraFinal = fechaHoraFinal;
        this.inscripciones = new ArrayList<>();
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNombreInstructor() {
        return nombreInstructor;
    }

    public int getCapacidadMax() {
        return capacidadMax;
    }

    public LocalDateTime getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public LocalDateTime getFechaHoraFinal() {
        return fechaHoraFinal;
    }

    public ArrayList<Inscripcion> getInscripciones() {
        return inscripciones;
    }

    public Long getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }
    
    
    
    
    
    
    
    
    
}
