/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author luisb
 */
import control.ControlInscripciones;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import model.domain.Taller;

public class PanelTalleres extends JPanel {
    private JPanel contenedorLista;
    private JScrollPane scroll;
    private TarjetaTaller tarjetaActiva = null;

    public PanelTalleres() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JLabel titulo = new JLabel("📋 Talleres Disponibles");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        titulo.setBorder(new EmptyBorder(10, 15, 15, 10));
        add(titulo, BorderLayout.NORTH);

        contenedorLista = new JPanel();
        contenedorLista.setLayout(new BoxLayout(contenedorLista, BoxLayout.Y_AXIS));
        contenedorLista.setBackground(Color.WHITE);
        contenedorLista.setBorder(new EmptyBorder(0, 10, 0, 10));

        scroll = new JScrollPane(contenedorLista);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16); // Scroll suave
        add(scroll, BorderLayout.CENTER);
    }

    public void cargarTalleres(ArrayList<Taller> lista, ControlInscripciones control) {
        contenedorLista.removeAll();
        tarjetaActiva = null; 

        for (int i = 0; i < lista.size(); i++) {
            Taller t = lista.get(i);
            TarjetaTaller tarjeta = new TarjetaTaller(t, false, control);
            
            tarjeta.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    actualizarSeleccion(tarjeta);
                    control.buscarTaller(String.valueOf(t.getId()));
                }
            });

            contenedorLista.add(tarjeta);
            contenedorLista.add(Box.createRigidArea(new Dimension(0, 10)));
            
            if(i == 0) {
                actualizarSeleccion(tarjeta);
            }
        }
        
        contenedorLista.revalidate();
        contenedorLista.repaint();
    }

    private void actualizarSeleccion(TarjetaTaller nuevaTarjeta) {
        if (tarjetaActiva != null) {
            tarjetaActiva.marcarSeleccionado(false);
        }
        
        nuevaTarjeta.marcarSeleccionado(true);
        tarjetaActiva = nuevaTarjeta;
    }
}
