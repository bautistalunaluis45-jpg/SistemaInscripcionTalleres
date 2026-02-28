/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.domain;

import java.time.LocalDate;
import java.util.Random;

/**
 *
 * @author luisb
 */
public class Inscripcion {
    
    private static long contadorIds = 0;
    
    private String folio;
    private Alumno alumno;
    private Taller taller;
    private LocalDate fecha;

    public Inscripcion() {
    }

    public Inscripcion(Alumno alumno, Taller taller) {
        this.folio = new FolioGenerator().generarFolio();
        this.alumno = alumno;
        this.taller = taller;
        this.fecha = LocalDate.now();
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public Taller getTaller() {
        return taller;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getFolio() {
        return folio;
    }
      
    
    private static class FolioGenerator {
        private static final Random random = new Random();
        public String generarFolio() {
            int numeros = 1000 + random.nextInt(9000);
            char letra1 = (char) ('A' + random.nextInt(26));
            char letra2 = (char) ('A' + random.nextInt(26));
            return String.format("ISW-%d-%c%c", numeros, letra1, letra2);
        }
    }
}
