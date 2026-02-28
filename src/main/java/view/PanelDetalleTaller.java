package view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import model.domain.Taller;
import model.dto.InscripcionResponseDTO;

public class PanelDetalleTaller extends JPanel {
    private JLabel lblNombre, lblInstructor, lblFecha, lblHorario;
    private JTextArea txtDescripcion;

    public PanelDetalleTaller() {
        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);
        // Borde exterior suave con título azul
        setBorder(new CompoundBorder(
            new LineBorder(new Color(230, 235, 245), 1, true),
            new EmptyBorder(20, 25, 20, 25)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        // 1. Título de sección (Azul pequeño)
        JLabel sub = new JLabel("DETALLES DEL TALLER SELECCIONADO");
        sub.setFont(new Font("SansSerif", Font.BOLD, 11));
        sub.setForeground(new Color(70, 120, 250));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        gbc.insets = new Insets(0, 0, 15, 0);
        add(sub, gbc);

        // 2. Nombre del Taller
        JLabel tagNombre = new JLabel("NOMBRE DEL TALLER");
        tagNombre.setFont(new Font("SansSerif", Font.BOLD, 10));
        tagNombre.setForeground(Color.GRAY);
        gbc.gridy = 1; gbc.gridwidth = 1; gbc.insets = new Insets(0, 0, 5, 0);
        add(tagNombre, gbc);

        lblNombre = new JLabel("Seleccione un taller de la lista...");
        lblNombre.setFont(new Font("SansSerif", Font.BOLD, 22));
        gbc.gridy = 2; gbc.weightx = 1.0;
        add(lblNombre, gbc);

        // 3. Instructor
        JLabel tagInst = new JLabel("INSTRUCTOR");
        tagInst.setFont(new Font("SansSerif", Font.BOLD, 10));
        tagInst.setForeground(Color.GRAY);
        gbc.gridy = 3; gbc.insets = new Insets(15, 0, 5, 0);
        add(tagInst, gbc);

        lblInstructor = new JLabel("-");
        lblInstructor.setFont(new Font("SansSerif", Font.PLAIN, 16));
        gbc.gridy = 4;
        add(lblInstructor, gbc);

        // --- COLUMNAS DE FECHA Y HORARIO (A la derecha) ---
        gbc.weightx = 0; // No queremos que estas columnas empujen
        
        // Fecha
        JLabel tagFecha = new JLabel("FECHA");
        tagFecha.setFont(new Font("SansSerif", Font.BOLD, 10));
        tagFecha.setForeground(Color.GRAY);
        gbc.gridx = 1; gbc.gridy = 1; gbc.insets = new Insets(0, 40, 5, 0);
        add(tagFecha, gbc);

        lblFecha = new JLabel("-");
        lblFecha.setFont(new Font("SansSerif", Font.BOLD, 15));
        gbc.gridy = 2; gbc.insets = new Insets(0, 40, 0, 0);
        add(lblFecha, gbc);

        // Horario
        JLabel tagHora = new JLabel("HORARIO");
        tagHora.setFont(new Font("SansSerif", Font.BOLD, 10));
        tagHora.setForeground(Color.GRAY);
        gbc.gridx = 2; gbc.gridy = 1; gbc.insets = new Insets(0, 40, 5, 0);
        add(tagHora, gbc);

        lblHorario = new JLabel("-");
        lblHorario.setFont(new Font("SansSerif", Font.BOLD, 15));
        gbc.gridy = 2; gbc.insets = new Insets(0, 40, 0, 0);
        add(lblHorario, gbc);

        // 4. Descripción (Cuadrito Azul como la imagen)
        txtDescripcion = new JTextArea("Seleccione un taller para ver su descripción detallada.");
        txtDescripcion.setWrapStyleWord(true);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setEditable(false);
        txtDescripcion.setFont(new Font("SansSerif", Font.ITALIC, 13));
        txtDescripcion.setForeground(new Color(30, 80, 150));
        txtDescripcion.setBackground(new Color(245, 250, 255));
        txtDescripcion.setBorder(new EmptyBorder(15, 15, 15, 15));

        gbc.gridx = 1; gbc.gridy = 3;
        gbc.gridwidth = 2; gbc.gridheight = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(15, 40, 0, 0);
        add(txtDescripcion, gbc);
    }

    public void actualizarDatos(InscripcionResponseDTO response) {
        Taller taller = (Taller) response.getDatos();
        DateTimeFormatter diaFormatter = DateTimeFormatter.ofPattern("EEEE, dd 'de' MMMM");
        DateTimeFormatter horaFormatter = DateTimeFormatter.ofPattern("HH:mm");
        
        lblNombre.setText(taller.getNombre());
        lblInstructor.setText(taller.getNombreInstructor());
        lblFecha.setText(taller.getFechaHoraInicio().format(diaFormatter));
        lblHorario.setText(taller.getFechaHoraInicio().format(horaFormatter) + " - " + 
                          taller.getFechaHoraFinal().format(horaFormatter) + " hrs");
        
        // Suponiendo que tu objeto Taller tiene getDescripcion()
        txtDescripcion.setText("\"" + taller.getDescripcion() + "\"");
        
        revalidate();
        repaint();
    }
}