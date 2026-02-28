/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import control.ControlInscripciones;
import java.awt.BorderLayout;
import java.awt.Color;
import static java.awt.Color.WHITE;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import model.domain.Alumno;
import model.domain.Inscripcion;
import model.domain.Taller;
import model.dto.InscripcionResponseDTO;
import static model.dto.TipoEvento.ALUMNO_ENCONTRADO;

/**
 *
 * @author luisb
 */
public class InscripcionView extends JFrame implements InscripcionObserver{
    
    private PanelTalleres panelListaTalleres; 
    private PanelDetalleTaller panelDetalle;       // NUEVO
    private PanelInscripcionEstudiante panelForm; // NUEVO
    private ControlInscripciones control;
    private JPanel panelDerecho;

    
    public InscripcionView(ControlInscripciones control) {
        this.control = control;
        
        this.control.addObserver(this);
                
        setTitle("Sistema de Registro - Semana de ISW");
        setSize(1200, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        setLayout(new BorderLayout());

        add(crearHeader(), BorderLayout.NORTH);

        JPanel contenedorCentral = new JPanel(new GridBagLayout());
        contenedorCentral.setBackground(new Color(245, 247, 250)); // Gris muy claro
        contenedorCentral.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;

        panelListaTalleres = new PanelTalleres(); 
        gbc.gridx = 0;
        gbc.weightx = 0.35; // Ocupa el 30% del ancho
        gbc.fill = GridBagConstraints.BOTH;
        panelListaTalleres.setMinimumSize(new Dimension(350, 0));
        contenedorCentral.add(panelListaTalleres, gbc);

        panelDerecho = crearPanelDerecho();
        gbc.gridx = 1;
        gbc.weightx = 0.7; 
        gbc.insets = new Insets(0, 20, 0, 0); // 
        contenedorCentral.add(panelDerecho, gbc);

        add(contenedorCentral, BorderLayout.CENTER);

        control.talleresDisponibles();

    }
    
    private JPanel crearHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(26, 51, 126)); 
        header.setPreferredSize(new Dimension(0, 60));
        
        JLabel titulo = new JLabel("  Semana de ISW | Portal de Registro");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        header.add(titulo, BorderLayout.WEST);
        
        return header;
    }

    private JPanel crearPanelDerecho() {
        JPanel contenedorDerecho = new JPanel(new GridBagLayout());
    contenedorDerecho.setOpaque(false);

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.fill = GridBagConstraints.BOTH;
    gbc.gridx = 0;
    gbc.weightx = 1.0;

    panelDetalle = new PanelDetalleTaller();
    gbc.gridy = 0;
    gbc.weighty = 0.0; 
    gbc.insets = new Insets(0, 0, 15, 0);
    contenedorDerecho.add(panelDetalle, gbc);

    panelForm = new PanelInscripcionEstudiante(this.control);
    gbc.gridy = 1;
    gbc.weighty = 1.0; 
    gbc.insets = new Insets(0, 0, 0, 0); 
    contenedorDerecho.add(panelForm, gbc);

    return contenedorDerecho;
}
    
   
    
    @Override
    public void update(InscripcionResponseDTO response) {
    // Usamos el Enum  definimos para saber qué pintar
        switch (response.getTipoEvento()) {

            case TALLERES_DISPONIBLES:
                panelListaTalleres.cargarTalleres(new ArrayList<>((List<Taller>) response.getDatos()), control);
                break;
            case ALUMNO_ENCONTRADO:
                // El modelo encontró al alumno, mandamos los datos al panel inferior
                panelForm.cargarDatosEncontrados(response);
                break;

            case TALLER_ECONTRADO:
                // El usuario seleccionó un taller de la lista izquierda
                panelDetalle.actualizarDatos(response);
                break;

            case INSCRIPCION_EXITOSA:
                // Mostramos el ticket detallado que diseñamos
                TicketPopUp ticket = new TicketPopUp(this, response);
                ticket.setVisible(true);
                break;


            case ERROR_ID_NO_ENCONTRADO:
                new AvisoPopUp(this, "Matrícula No Encontrada", 
                    "El ID ingresado no coincide con ningún estudiante registrado.", 
                    AvisoPopUp.TipoAviso.ERROR).setVisible(true);
                break;

            case ERROR_CUPO_LLENO:
                new AvisoPopUp(this, "Taller sin Cupo", 
                    "Lo sentimos, el taller seleccionado ha alcanzado su límite de inscritos.", 
                    AvisoPopUp.TipoAviso.INFO).setVisible(true);
                break;

            case ERROR_YA_INSCRITO:
            case ERROR_ALUMNO_DUPLICADO:
                new AvisoPopUp(this, "Registro Existente", 
                    "El estudiante ya se encuentra inscrito en este taller.", 
                    AvisoPopUp.TipoAviso.INFO).setVisible(true);
                break;

            case ERROR_HORARIO_SOLAPADO:
                new AvisoPopUp(this, "Conflicto de Horario", 
                    "El alumno ya tiene otro taller registrado en este mismo bloque de tiempo.", 
                    AvisoPopUp.TipoAviso.ERROR).setVisible(true);
                break;

            default:
                // Error genérico por si ocurre algo inesperado
                new AvisoPopUp(this, "Aviso del Sistema", 
                        "A",
                        AvisoPopUp.TipoAviso.INFO).setVisible(true);
                break;
        }
    }
    
    
    
}
