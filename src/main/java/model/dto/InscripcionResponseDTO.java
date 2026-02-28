/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dto;

/**
 *
 * @author luisb
 */
public class InscripcionResponseDTO {
    private TipoEvento tipoEvento;
    private boolean success;
    private Object datos;

    public InscripcionResponseDTO() {
        
    }

    public InscripcionResponseDTO(TipoEvento tipoEvento, boolean success, Object datos) {
        this.tipoEvento = tipoEvento;
        this.success = success;
        this.datos = datos;
    }

    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public boolean isSuccess() {
        return success;
    }

    public Object getDatos() {
        return datos;
    }
          
}
