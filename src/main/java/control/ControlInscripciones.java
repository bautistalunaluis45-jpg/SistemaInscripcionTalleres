/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import model.domain.Alumno;
import model.domain.Taller;
import model.logic.InscripcionModel;
import view.AvisoPopUp;
import view.InscripcionObserver;

/**
 *
 * @author luisb
 */

public class ControlInscripciones {

    private final InscripcionModel model;
    private Long idTallerSeleccionado;

    public ControlInscripciones(InscripcionModel model) {
        this.model = model;
    }

   
    public void seleccionarTaller(Long id) {
        this.idTallerSeleccionado = id;
    }
    
    public void buscarAlumno(String id) {
        if (validarFormatoId(id)) {
            model.buscarAlumnoPorId(Long.parseLong(id));
        } else {
            new AvisoPopUp(null, "Id no válido", 
                    "El id  debe ser numérico", 
                    AvisoPopUp.TipoAviso.ERROR).setVisible(true);
                return;
        }
    }

    public void buscarTaller(String id) {
        if (validarFormatoId(id)) {
            model.buscarTallerPorId(Long.parseLong(id));
        } else {
            System.out.println("Error: Formato de ID de Taller no es un Long.");
        }
    }

    public void talleresDisponibles() {
        model.consultarTalleresDisponibles();
    }

    /**
     * Coordina la inscripción validando que los datos tengan sentido antes de procesar.
     */
    public void inscribirse(String idAlumno ) {
        if (idTallerSeleccionado == null) {
            new AvisoPopUp(null, "Seleccione un taller", 
                    "Tiene que seleccionar un taller para poder inscribirse", 
                    AvisoPopUp.TipoAviso.ERROR).setVisible(true);
                return;
        }
        
        if (validarFormatoId(idAlumno)) {
            long idA = Long.parseLong(idAlumno);
            long idT = idTallerSeleccionado;
            if (idTallerSeleccionado == null) {
                return;
            }
            model.inscribirEnTaller(idT,idA);
        }
    }

    /**
     * Valida que el String sea transformable a un LONG id.
     * Si no es un número, evita que el programa truene (Exception).
     */
    public boolean validarFormatoId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        try {
            Long.parseLong(id);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    public void addObserver(InscripcionObserver observer) {
        model.addSubscriber(observer);
    }
}