/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.logic;

import java.util.ArrayList;
import java.util.List;
import model.domain.Alumno;
import model.domain.Inscripcion;
import model.domain.Taller;
import model.dto.InscripcionResponseDTO;
import model.dto.TipoEvento;
import model.repository.IAlumnoRepository;
import model.repository.IInscripcionRepository;
import model.repository.ITallerRepository;
import view.InscripcionObserver;

/**
 *
 * @author luisb
 */
public class InscripcionModel {
    private List<InscripcionObserver> subscribers;
    private final IAlumnoRepository alumnoRepo;
    private final ITallerRepository tallerRepo;
    private final IInscripcionRepository inscripcionRepo;

    public InscripcionModel(IAlumnoRepository alumnoRepo, ITallerRepository tallerRepo, IInscripcionRepository inscripcionRepo) {
        subscribers = new ArrayList<>();
        this.alumnoRepo = alumnoRepo;
        this.tallerRepo = tallerRepo;
        this.inscripcionRepo = inscripcionRepo;
    }
    
    public void buscarAlumnoPorId(Long id) {
        Alumno alumno = obtenerAlumno(id);
        if(alumno == null) {
            InscripcionResponseDTO response = new InscripcionResponseDTO(TipoEvento.ERROR_ID_NO_ENCONTRADO, false, id);
            notify(response);
        } else {
            InscripcionResponseDTO response = new InscripcionResponseDTO(TipoEvento.ALUMNO_ENCONTRADO, true, alumno);
            notify(response);
        }
    }
    
    public void buscarTallerPorId(Long id) {
        Taller taller = obtenerTaller(id);
        if(taller == null) {
            InscripcionResponseDTO response = new InscripcionResponseDTO(TipoEvento.ERROR_ID_NO_ENCONTRADO, false, id);
            notify(response);
        } else {
            InscripcionResponseDTO response = new InscripcionResponseDTO(TipoEvento.TALLER_ECONTRADO, true, taller);
            notify(response);
        }
    }
    
    public void inscribirEnTaller(Long idTaller, Long idAlumno) {
        Alumno alumno = obtenerAlumno(idAlumno);
        if (alumno == null) {
            notify(new InscripcionResponseDTO(
                    TipoEvento.ERROR_ID_NO_ENCONTRADO, false, idAlumno));
            return;
        }

        Taller taller = obtenerTaller(idTaller);
        if (taller == null) {
            notify(new InscripcionResponseDTO(
                    TipoEvento.ERROR_ID_NO_ENCONTRADO, false, idTaller));
            return;
        }
        
        if(yaInscrito(taller, alumno)) {
            notify(new InscripcionResponseDTO(
                        TipoEvento.ERROR_YA_INSCRITO, false, taller));
                return;
        }
        
        if(!tieneCupoDisponibleTaller(taller)) {
            notify(new InscripcionResponseDTO(
                    TipoEvento.ERROR_CUPO_LLENO, false, taller));
            return;
        }
        
        if(!puedeInscribirseEn(taller, alumno)) {
            System.out.println("Holaaa");
            notify(new InscripcionResponseDTO(
                    TipoEvento.ERROR_HORARIO_SOLAPADO, false, taller));
            return;
        }
        
        Inscripcion inscripcion = new Inscripcion(alumno, taller);
        inscripcionRepo.addInscripcion(inscripcion);
        
        InscripcionResponseDTO response = new InscripcionResponseDTO(TipoEvento.INSCRIPCION_EXITOSA, true, inscripcion);
        
        notify(response);
    
    }
    
    private boolean puedeInscribirseEn(Taller taller, Alumno alumno) {
        List<Inscripcion> inscripciones = inscripcionRepo.getByAlumno(alumno);
        for(Inscripcion i: inscripciones) {
            if(i.getTaller().getFechaHoraInicio().isBefore(taller.getFechaHoraFinal()) && taller.getFechaHoraInicio().isBefore(i.getTaller().getFechaHoraFinal())) {
                System.out.println("false");
                return false;
            }
        }
        System.out.println("true");

        return true;
    }
    
    public boolean yaInscrito(Taller taller, Alumno alumno) {
        List<Inscripcion> inscripciones = inscripcionRepo.getByAlumno(alumno);
        for(Inscripcion i : inscripciones) {
            if(i.getTaller().equals(taller)) {
                return true;
            }
        }
        return false;
    }
    
    public void consultarTalleresDisponibles() {
        List<Taller> talleres = tallerRepo.getAll();
        InscripcionResponseDTO response = new InscripcionResponseDTO(TipoEvento.TALLERES_DISPONIBLES, true, talleres);
        notify(response);
        
    }
    
    
    
    private Alumno obtenerAlumno(Long id) {
        return alumnoRepo.getById(id);
    }

    private Taller obtenerTaller(Long id) {
        return tallerRepo.getById(id);
    }
    
    private boolean tieneCupoDisponibleTaller(Taller taller) {
            return inscripcionRepo.getCantidadInscripciones(taller) < taller.getCapacidadMax();
    }
    
    public void addSubscriber(InscripcionObserver observer) {
        subscribers.add(observer);
    }
    
    public void notify(InscripcionResponseDTO response) {
        for(InscripcionObserver o: subscribers) {
            o.update(response);
        }
    }
    
    
    
    
    
    
    
    
    
}
