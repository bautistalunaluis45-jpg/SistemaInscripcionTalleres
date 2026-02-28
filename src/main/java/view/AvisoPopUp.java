/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author luisb
 */
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class AvisoPopUp extends JDialog {

    public enum TipoAviso {
        ERROR(new Color(220, 53, 69), "✕"), 
        EXITO(new Color(40, 167, 69), "✓"), 
        INFO(new Color(37, 99, 235), "i");

        final Color color;
        final String simbolo;
        TipoAviso(Color c, String s) { this.color = c; this.simbolo = s; }
    }

    public AvisoPopUp(JFrame parent, String titulo, String mensaje, TipoAviso tipo) {
        super(parent, true);
        setUndecorated(true);
        setSize(350, 250);
        setLocationRelativeTo(parent);

        // Panel Principal
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(new LineBorder(new Color(230, 230, 230), 1));
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel lblIcono = new JLabel(tipo.simbolo, JLabel.CENTER);
        lblIcono.setFont(new Font("Arial", Font.BOLD, 24));
        lblIcono.setForeground(tipo.color);
        lblIcono.setPreferredSize(new Dimension(60, 60));
        lblIcono.setOpaque(true);
        lblIcono.setBackground(new Color(tipo.color.getRed(), tipo.color.getGreen(), tipo.color.getBlue(), 30)); // Fondo tenue
        lblIcono.setBorder(new LineBorder(tipo.color, 2, true)); 
        
        // Hacer el borde realmente circular (truco con UI personalizada o redondear esquinas)
        gbc.gridy = 0; gbc.insets = new Insets(20, 0, 15, 0);
        mainPanel.add(lblIcono, gbc);

        // 2. Título
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(30, 41, 59));
        gbc.gridy = 1; gbc.insets = new Insets(0, 20, 10, 20);
        mainPanel.add(lblTitulo, gbc);

        // 3. Mensaje
        JLabel lblMensaje = new JLabel("<html><center>" + mensaje + "</center></html>");
        lblMensaje.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblMensaje.setForeground(new Color(100, 116, 139));
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(lblMensaje, gbc);

        // 4. Botón de Acción
        JButton btnAccion = new JButton(tipo == TipoAviso.ERROR ? "Reintentar" : "Aceptar");
        btnAccion.setBackground(tipo.color);
        btnAccion.setForeground(Color.WHITE);
        btnAccion.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnAccion.setFocusPainted(false);
        btnAccion.setBorder(new EmptyBorder(10, 40, 10, 40));
        btnAccion.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAccion.addActionListener(e -> dispose());

        gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.insets = new Insets(20, 0, 20, 0);
        mainPanel.add(btnAccion, gbc);

        add(mainPanel);
    }
}
