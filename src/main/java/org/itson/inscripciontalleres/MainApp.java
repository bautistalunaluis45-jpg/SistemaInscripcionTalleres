package org.itson.inscripciontalleres;

import control.ControlInscripciones;
import model.repository.*;
import view.InscripcionView;
import javax.swing.SwingUtilities;
import java.time.LocalDateTime;
import model.domain.Alumno;
import model.domain.Taller;
import model.logic.InscripcionModel;

public class MainApp {

    public static void main(String[] args) {
        // 1. Inicializar los Repositorios (Capa de Entidades/Datos)
        IAlumnoRepository alumnoRepo = new AlumnoRepository();
        ITallerRepository tallerRepo = new TallerRepository();
        IInscripcionRepository inscripcionRepo = new InscripcionRepository();
        
        InscripcionModel model = new InscripcionModel(alumnoRepo, tallerRepo, inscripcionRepo);

        prepararDatosDePrueba(alumnoRepo, tallerRepo);

       
        ControlInscripciones control = new ControlInscripciones(model);

        
        SwingUtilities.invokeLater(() -> {
            InscripcionView vista = new InscripcionView(control);
            vista.setVisible(true);
        });
    }

    private static void prepararDatosDePrueba(IAlumnoRepository alumnoRepo, ITallerRepository tallerRepo) {
        
        // ====== ALUMNOS ======
        
        String descripcin = "Lorem ipsum dolor sit amet consectetur adipiscing elit.  Pretium tellus duis convallis tempus leo eu aenean."
;
        alumnoRepo.add(new Alumno(1L, "Luis", "Bautista", "Luna", "ISW", 6));
        alumnoRepo.add(new Alumno(2L, "Ana", "Lopez", "Garcia", "LAE", 4));
        alumnoRepo.add(new Alumno(3L, "Carlos", "Ramirez", "Mendoza", "ISC", 8));
        alumnoRepo.add(new Alumno(4L, "Mariana", "Torres", "Hernandez", "ISW", 5));
        alumnoRepo.add(new Alumno(5L, "Diego", "Martinez", "Soto", "IIND", 7));
        // ... puedes agregar el resto de tus 20 alumnos aquí ...

        // ====== TALLERES ======
        tallerRepo.add(new Taller(1L, "Java Avanzado", "Carlos Perez", 30,
            LocalDateTime.of(2026, 3, 10, 10, 0), LocalDateTime.of(2026, 3, 10, 12, 0), descripcin));

        tallerRepo.add(new Taller(2L, "Bases de Datos", "Ana Lopez", 25,
            LocalDateTime.of(2026, 3, 10, 11, 0), LocalDateTime.of(2026, 3, 10, 13, 0), descripcin));

        // Taller con cupo muy bajo para probar el ERROR_CUPO_LLENO
        tallerRepo.add(new Taller(4L, "Redes", "Laura Martinez", 2,
            LocalDateTime.of(2026, 3, 11, 9, 0), LocalDateTime.of(2026, 3, 11, 11, 0), descripcin));
        
        tallerRepo.add(new Taller(5L, "Inteligencia Artificial", "Jorge Ramirez", 20,
            LocalDateTime.of(2026, 3, 11, 10, 30), LocalDateTime.of(2026, 3, 11, 12, 30), descripcin));
        
        // Talleres adicionales para probar el scroll
        tallerRepo.add(new Taller(6L, "Desarrollo Web con React", "Miguel Sánchez", 30,
            LocalDateTime.of(2026, 3, 12, 8, 0), LocalDateTime.of(2026, 3, 12, 10, 0), descripcin));

        tallerRepo.add(new Taller(7L, "Ciberseguridad Ética", "Sofía Castro", 15,
            LocalDateTime.of(2026, 3, 12, 10, 30), LocalDateTime.of(2026, 3, 12, 12, 30), descripcin));

        tallerRepo.add(new Taller(8L, "Arquitectura de Microservicios", "Ricardo Ruiz", 25,
            LocalDateTime.of(2026, 3, 12, 14, 0), LocalDateTime.of(2026, 3, 12, 16, 0), descripcin));

        tallerRepo.add(new Taller(9L, "Introducción a Docker y K8s", "Elena Gómez", 20,
            LocalDateTime.of(2026, 3, 13, 9, 0), LocalDateTime.of(2026, 3, 13, 11, 0), descripcin));

        tallerRepo.add(new Taller(10L, "Machine Learning con Python", "Fernando Díaz", 22,
            LocalDateTime.of(2026, 3, 13, 11, 30), LocalDateTime.of(2026, 3, 13, 13, 30), descripcin));

        tallerRepo.add(new Taller(11L, "Diseño de Interfaces (UX/UI)", "Claudia Torres", 18,
            LocalDateTime.of(2026, 3, 14, 10, 0), LocalDateTime.of(2026, 3, 14, 12, 0), descripcin));

        tallerRepo.add(new Taller(12L, "Metodologías Ágiles (Scrum)", "Pablo Herrera", 40,
            LocalDateTime.of(2026, 3, 14, 15, 0), LocalDateTime.of(2026, 3, 14, 17, 0), descripcin));

        System.out.println(">>> Datos de prueba cargados correctamente.");
    }
}