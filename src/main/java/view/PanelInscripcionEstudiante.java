package view;

import control.ControlInscripciones;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import model.domain.Alumno;
import model.dto.InscripcionResponseDTO;

public class PanelInscripcionEstudiante extends JPanel {

    private JTextField txtBusqueda, txtNombre, txtApellidoP, txtApellidoM, txtSemestre, txtPrograma;
    private JButton btnBuscar, btnConfirmar, btnCancelar;
    private JLabel lblStatusVerificado;

    public PanelInscripcionEstudiante(ControlInscripciones control) {
        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);
        
        // Reducimos el margen interno del panel (de 25 a 15)
        setBorder(new CompoundBorder(
            new LineBorder(new Color(235, 240, 250), 1, true),
            new EmptyBorder(12, 20, 12, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        // Insets más pequeños (de 6 a 3) para pegar más los elementos
        gbc.insets = new Insets(3, 5, 3, 5); 

        // --- HEADER ---
        JLabel lblTitulo = new JLabel("📝 Inscripción del Estudiante");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTitulo.setForeground(new Color(50, 80, 150));
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.5;
        add(lblTitulo, gbc);

        lblStatusVerificado = new JLabel("✔ Verificado");
        lblStatusVerificado.setForeground(new Color(40, 180, 100));
        lblStatusVerificado.setFont(new Font("SansSerif", Font.BOLD, 11));
        lblStatusVerificado.setHorizontalAlignment(SwingConstants.RIGHT);
        lblStatusVerificado.setVisible(false); 
        gbc.gridx = 1; 
        add(lblStatusVerificado, gbc);

        // --- MATRÍCULA ---
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        gbc.insets = new Insets(8, 5, 2, 5); // Un poco de espacio arriba del grupo
        add(crearLabelCampo("MATRÍCULA"), gbc);

        JPanel pnlBusquedaCompuesta = new JPanel(new BorderLayout(0, 0));
        pnlBusquedaCompuesta.setBackground(Color.WHITE);
        pnlBusquedaCompuesta.setBorder(new LineBorder(new Color(226, 232, 240), 1, true));

        txtBusqueda = new JTextField();
        txtBusqueda.setBorder(new EmptyBorder(5, 10, 5, 10)); // Reducimos padding interno
        
        btnBuscar = new JButton("🔍 Buscar");
        btnBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBuscar.setBackground(new Color(245, 247, 251));
        btnBuscar.setFocusPainted(false);
        btnBuscar.setBorder(new EmptyBorder(0, 15, 0, 15));
        btnBuscar.addActionListener(e -> control.buscarAlumno(txtBusqueda.getText()));

        pnlBusquedaCompuesta.add(txtBusqueda, BorderLayout.CENTER);
        pnlBusquedaCompuesta.add(btnBuscar, BorderLayout.EAST);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 5, 8, 5);
        add(pnlBusquedaCompuesta, gbc);

        // --- FILAS DE DATOS ---
        gbc.gridwidth = 1; 
        gbc.insets = new Insets(2, 5, 1, 5); // Compactado máximo
        
        // Fila 1
        gbc.gridy = 3; gbc.gridx = 0; add(crearLabelCampo("NOMBRE"), gbc);
        gbc.gridx = 1; add(crearLabelCampo("APELLIDO PATERNO"), gbc);

        txtNombre = crearTextFieldCompacto();
        gbc.gridy = 4; gbc.gridx = 0; add(txtNombre, gbc);
        txtApellidoP = crearTextFieldCompacto();
        gbc.gridx = 1; add(txtApellidoP, gbc);

        // Fila 2
        gbc.gridy = 5; gbc.gridx = 0; add(crearLabelCampo("APELLIDO MATERNO"), gbc);
        gbc.gridx = 1; add(crearLabelCampo("SEMESTRE"), gbc);

        txtApellidoM = crearTextFieldCompacto();
        gbc.gridy = 6; gbc.gridx = 0; add(txtApellidoM, gbc);
        txtSemestre = crearTextFieldCompacto();
        gbc.gridx = 1; add(txtSemestre, gbc);

        // Fila 3
        gbc.gridwidth = 2; gbc.gridy = 7; gbc.gridx = 0;
        add(crearLabelCampo("PROGRAMA EDUCATIVO"), gbc);
        txtPrograma = crearTextFieldCompacto();
        gbc.gridy = 8; add(txtPrograma, gbc);

        // --- INFO BOX (Más pequeño) ---
        JTextArea info = new JTextArea("Confirme que los datos sean correctos para finalizar.");
        info.setWrapStyleWord(true); info.setLineWrap(true); info.setEditable(false);
        info.setFont(new Font("SansSerif", Font.PLAIN, 11));
        info.setBackground(new Color(242, 247, 255));
        info.setBorder(new EmptyBorder(8, 10, 8, 10));
        
        gbc.gridy = 9; 
        gbc.insets = new Insets(10, 5, 10, 5);
        add(info, gbc);

        // --- BOTONES ---
        JPanel pnlBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        pnlBotones.setOpaque(false);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setPreferredSize(new Dimension(100, 32)); // Más bajitos
        btnCancelar.addActionListener(e -> limpiarCampos());

        btnConfirmar = new JButton("Confirmar Inscripción →");
        btnConfirmar.setBackground(new Color(45, 105, 235));
        btnConfirmar.setForeground(Color.WHITE);
        btnConfirmar.setPreferredSize(new Dimension(180, 32));
        btnConfirmar.setEnabled(false);
        btnConfirmar.addActionListener(e -> control.inscribirse(txtBusqueda.getText()));

        pnlBotones.add(btnCancelar);
        pnlBotones.add(btnConfirmar);

        gbc.gridy = 10;
        gbc.insets = new Insets(5, 0, 0, 0);
        add(pnlBotones, gbc);
    }

    private JLabel crearLabelCampo(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("SansSerif", Font.BOLD, 9)); // Fuente más pequeña
        label.setForeground(new Color(130, 140, 160));
        return label;
    }

    private JTextField crearTextFieldCompacto() {
        JTextField tf = new JTextField();
        tf.setEditable(false);
        tf.setPreferredSize(new Dimension(0, 28)); // Altura reducida de 38 a 28
        tf.setBackground(new Color(250, 251, 254));
        tf.setBorder(new LineBorder(new Color(230, 235, 245), 1, true));
        return tf;
    }

    private void limpiarCampos() {
        txtBusqueda.setText("");
        txtNombre.setText("");
        txtApellidoP.setText("");
        txtApellidoM.setText("");
        txtSemestre.setText("");
        txtPrograma.setText("");
        btnConfirmar.setEnabled(false);
        lblStatusVerificado.setVisible(false);
    }

    public void cargarDatosEncontrados(InscripcionResponseDTO response) {
        if (response.getDatos() instanceof Alumno alumno) {
            txtNombre.setText(alumno.getNombre());
            txtApellidoP.setText(alumno.getApellidoPaterno());
            txtApellidoM.setText(alumno.getApellidoMaterno());
            txtSemestre.setText(String.valueOf(alumno.getSemestre()));
            txtPrograma.setText(alumno.getPrograma());
            lblStatusVerificado.setVisible(true);
            btnConfirmar.setEnabled(true); 
        }
    }
}