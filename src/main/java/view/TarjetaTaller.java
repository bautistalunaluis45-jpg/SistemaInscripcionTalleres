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
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import model.domain.Taller;

public class TarjetaTaller extends JPanel {
    private static final Color COLOR_SELECCIONADO = new Color(240, 247, 255);
    private static final Color BORDE_SELECCIONADO = new Color(180, 210, 255);
    private static final Color COLOR_NORMAL = Color.WHITE;
    private static final Color BORDE_NORMAL = new Color(230, 230, 230);
    
    public TarjetaTaller(Taller taller, boolean esSeleccionado, ControlInscripciones control) {
        setLayout(new GridBagLayout());
        setBackground(esSeleccionado ? new Color(240, 247, 255) : Color.WHITE);
        
        setBorder(new CompoundBorder(
            new LineBorder(esSeleccionado ? new Color(180, 210, 255) : new Color(230, 230, 230), 1, true),
            new EmptyBorder(10, 15, 10, 15)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel lblNombre = new JLabel(taller.getNombre());
        lblNombre.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblNombre.setForeground(new Color(26, 51, 126));
        gbc.gridx = 0; gbc.gridy = 0;
        add(lblNombre, gbc);

        

        JLabel lblInst = new JLabel(taller.getNombreInstructor());
        lblInst.setForeground(Color.GRAY);
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2; gbc.insets = new Insets(5, 0, 5, 0);
        add(lblInst, gbc);
        
        
        DateTimeFormatter diaFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter horaFormatter = DateTimeFormatter.ofPattern("HH:mm");
        String dia = taller.getFechaHoraInicio().format(diaFormatter);
        String horas = taller.getFechaHoraInicio().format(horaFormatter) + " - " + taller.getFechaHoraFinal().format(horaFormatter);
        
        JLabel lblMeta = new JLabel("📅 " + dia + "  🕒 " + horas);
        lblMeta.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblMeta.setForeground(new Color(120, 130, 150));
        gbc.gridy = 2;
        add(lblMeta, gbc);

        setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
        
        addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                control.seleccionarTaller(taller.getId());
                control.buscarTaller(String.valueOf(taller.getId()));
            }
        });
    }
    
    public void marcarSeleccionado(boolean seleccionado) {
        setBackground(seleccionado ? COLOR_SELECCIONADO : COLOR_NORMAL);
        setBorder(new CompoundBorder(
            new LineBorder(seleccionado ? BORDE_SELECCIONADO : BORDE_NORMAL, 1, true),
            new EmptyBorder(10, 15, 10, 15)
        ));
        repaint();
}
}