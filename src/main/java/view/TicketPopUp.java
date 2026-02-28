package view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import model.domain.Inscripcion;
import model.domain.Taller;
import model.dto.InscripcionResponseDTO;

public class TicketPopUp extends JDialog {

    private static final Color BLUE_DARK = new Color(26, 54, 142);
    private static final Color SUCCESS_GREEN = new Color(40, 167, 69, 40); 
    private static final Color SUCCESS_TEXT = new Color(40, 167, 69);
    private static final Color LIGHT_BG = new Color(248, 250, 252);
    private static final Color TEXT_GRAY = new Color(148, 163, 184);

    public TicketPopUp(JFrame parent, InscripcionResponseDTO response) {
        super(parent, true);
        Inscripcion inscripcion = (Inscripcion) response.getDatos();
        
        setUndecorated(true);
        setSize(420, 500);
        setLocationRelativeTo(parent);

        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(new Color(240, 240, 240));
        container.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel ticket = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                g2.dispose();
            }
        };
        ticket.setOpaque(false);
        ticket.setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BLUE_DARK);
                g2.fillRoundRect(0, 0, getWidth(), getHeight() + 20, 30, 30);
                g2.dispose();
            }
        };
        header.setOpaque(false);
        header.setPreferredSize(new Dimension(0, 70));
        header.setBorder(new EmptyBorder(0, 20, 0, 20));

        JLabel lblLogo = new JLabel("ISW SEMANA DE ISW");
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setFont(new Font("SansSerif", Font.BOLD, 14));

        JLabel lblStatus = new JLabel("✓ REGISTRO EXITOSO");
        lblStatus.setForeground(new Color(100, 255, 180));
        lblStatus.setFont(new Font("SansSerif", Font.BOLD, 11));
        lblStatus.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(100, 255, 180, 100), 1, true),
            new EmptyBorder(4, 10, 4, 10)
        ));

        header.add(lblLogo, BorderLayout.WEST);
        header.add(lblStatus, BorderLayout.EAST);

        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(25, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        gbc.gridy = 0; gbc.gridx = 0;
        content.add(createFieldLabel("ESTUDIANTE"), gbc);
        gbc.gridx = 1;
        JLabel lblMatH = createFieldLabel("MATRÍCULA");
        lblMatH.setHorizontalAlignment(SwingConstants.RIGHT);
        content.add(lblMatH, gbc);

        gbc.gridy = 1; gbc.gridx = 0;
        content.add(createValueLabel(inscripcion.getAlumno().getNombre() + " " + inscripcion.getAlumno().getApellidoPaterno()), gbc);
        gbc.gridx = 1;
        JLabel lblMatV = createValueLabel(String.valueOf(inscripcion.getAlumno().getId()));
        lblMatV.setHorizontalAlignment(SwingConstants.RIGHT);
        content.add(lblMatV, gbc);

        gbc.gridy = 2; gbc.gridx = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(25, 0, 0, 0);
        content.add(createFieldLabel("TALLER INSCRITO"), gbc);

        gbc.gridy = 3; gbc.insets = new Insets(0, 0, 0, 0);
        JLabel lblTaller = new JLabel(inscripcion.getTaller().getNombre());
        lblTaller.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTaller.setForeground(new Color(45, 105, 235));
        content.add(lblTaller, gbc);

        gbc.gridy = 4;
        JLabel lblInstr = new JLabel("Instr. " + inscripcion.getTaller().getNombreInstructor());
        lblInstr.setForeground(Color.GRAY);
        content.add(lblInstr, gbc);

        gbc.gridy = 5; gbc.insets = new Insets(25, 0, 20, 0);
        JPanel gridInfo = new JPanel(new GridLayout(1, 2, 15, 0));
        gridInfo.setOpaque(false);
        
        Taller t = inscripcion.getTaller();
        String dia = t.getFechaHoraInicio().format(DateTimeFormatter.ofPattern("dd 'de' MMMM"));
        String horas = t.getFechaHoraInicio().format(DateTimeFormatter.ofPattern("HH:mm")) + " - " + 
                       t.getFechaHoraFinal().format(DateTimeFormatter.ofPattern("HH:mm"));
        
        gridInfo.add(createInfoBox("📅 FECHA", dia));
        gridInfo.add(createInfoBox("🕒 HORARIO", horas));
        content.add(gridInfo, gbc);

        gbc.gridy = 6; gbc.insets = new Insets(10, 0, 15, 0);
        content.add(new JSeparator(), gbc);

        gbc.gridy = 7; gbc.insets = new Insets(0, 0, 5, 0);
        content.add(createFieldLabel("FOLIO DE REGISTRO"), gbc);
        gbc.gridy = 8;
        JLabel lblFolio = new JLabel(inscripcion.getFolio());
        lblFolio.setFont(new Font("Monospaced", Font.BOLD, 20));
        content.add(lblFolio, gbc);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(0, 0, 20, 0));

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setPreferredSize(new Dimension(350, 45));
        btnCerrar.setBackground(Color.WHITE);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorder(new LineBorder(new Color(230, 230, 230), 1, true));
        btnCerrar.addActionListener(e -> dispose());
        footer.add(btnCerrar);

        ticket.add(header, BorderLayout.NORTH);
        ticket.add(content, BorderLayout.CENTER);
        ticket.add(footer, BorderLayout.SOUTH);

        container.add(ticket, BorderLayout.CENTER);
        add(container);
    }

    private JLabel createFieldLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 10));
        l.setForeground(TEXT_GRAY);
        return l;
    }

    private JLabel createValueLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 19));
        l.setForeground(new Color(30, 41, 59));
        return l;
    }

    private JPanel createInfoBox(String title, String value) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(LIGHT_BG);
        p.setBorder(new EmptyBorder(12, 15, 12, 15));
        
        JLabel t = new JLabel(title);
        t.setFont(new Font("SansSerif", Font.BOLD, 10));
        t.setForeground(TEXT_GRAY);
        
        JLabel v = new JLabel(value);
        v.setFont(new Font("SansSerif", Font.BOLD, 14));
        v.setForeground(new Color(51, 65, 85));
        
        p.add(t, BorderLayout.NORTH);
        p.add(v, BorderLayout.CENTER);
        return p;
    }
}