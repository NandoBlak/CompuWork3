package view;

import CompuWork3.Controlador;
import CompuWork3.Empleado;
import CompuWork3.EmpleadoPermanente;
import CompuWork3.ReporteEmpleado;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class ConsultarReporteEmpleado extends JDialog {
    
    private static final Color COLOR_HEADER = new Color(51, 255, 204);
    private static final Color COLOR_BODY = new Color(255, 204, 255);
    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 16);
    
    private final Controlador controlador;
    private JTextField txtId;
    private JLabel lblEstado;
    private JLabel lblInfoEmpleado;
    private JTextArea txtAreaReporte;
    private JScrollPane scrollPane;
    private Empleado empleadoActual;
    public ConsultarReporteEmpleado(Frame parent, boolean modal, Controlador controlador) {
        super(parent, modal);
        this.controlador = controlador;
        initComponents();
        setLocationRelativeTo(parent);
        this.setIconImage(new ImageIcon(getClass().getResource("/images/Logo.png")).getImage());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setTitle("Consultar Reporte de Empleado");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        setPreferredSize(new Dimension(650, 550));
        getContentPane().setLayout(new BorderLayout());

        getContentPane().add(crearHeader("Consultar Reporte de Empleado"), BorderLayout.NORTH);
        getContentPane().add(crearCuerpo(), BorderLayout.CENTER);
        getContentPane().add(crearFooter(), BorderLayout.SOUTH);

        pack();
    }

    private JPanel crearHeader(String titulo) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_HEADER);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel(titulo, JLabel.CENTER);
        lblTitulo.setFont(FONT_TITLE);
        panel.add(lblTitulo, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearCuerpo() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(COLOR_BODY);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        txtId = new JTextField(20);
        txtId.setFont(FONT_LABEL);
        txtId.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 204, 204)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        txtId.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { buscarEmpleado(); }
            public void removeUpdate(DocumentEvent e) { buscarEmpleado(); }
            public void changedUpdate(DocumentEvent e) { buscarEmpleado(); }
        });

        lblEstado = new JLabel("");
        lblEstado.setFont(FONT_LABEL);

        lblInfoEmpleado = new JLabel("");
        lblInfoEmpleado.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblInfoEmpleado.setForeground(new Color(100, 100, 100));

        txtAreaReporte = new JTextArea(15, 50);
        txtAreaReporte.setFont(new Font("Consolas", Font.PLAIN, 13));
        txtAreaReporte.setEditable(false);
        txtAreaReporte.setBackground(Color.WHITE);
        txtAreaReporte.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        scrollPane = new JScrollPane(txtAreaReporte);
        scrollPane.setPreferredSize(new Dimension(580, 280));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;

        panel.add(crearEtiqueta("ID Empleado:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panel.add(txtId, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(lblEstado, gbc);

        gbc.gridy++;
        panel.add(lblInfoEmpleado, gbc);

        gbc.gridy++;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        gbc.insets = new Insets(15, 10, 10, 10);
        panel.add(scrollPane, gbc);

        return panel;
    }

    private JPanel crearFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        panel.setBackground(COLOR_BODY);

        JButton btnCerrar = crearBoton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());

        panel.add(btnCerrar);
        return panel;
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(FONT_LABEL);
        return label;
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(FONT_LABEL);
        boton.setBackground(new Color(51, 204, 204));
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }

    private void buscarEmpleado() {
        String idTexto = txtId.getText().trim();
        empleadoActual = null;
        lblEstado.setText("");
        lblInfoEmpleado.setText("");
        txtAreaReporte.setText("");

        if (idTexto.isEmpty()) {
            return;
        }

        String id = idTexto;
        Empleado emp = controlador.buscarEmpleadoPorId(id);
        
        if (emp != null) {
            empleadoActual = emp;
            lblEstado.setText("Empleado encontrado");
            lblEstado.setForeground(new Color(0, 150, 0));
            
            String tipo = emp instanceof EmpleadoPermanente ? "Permanente" : "Temporal";
            String info = String.format("Nombre: %s | Cargo: %s | Tipo: %s", 
                                      emp.getNombre(), emp.getCargo(), tipo);
            lblInfoEmpleado.setText(info);
            
            mostrarReporte(emp);
        } else {
            lblEstado.setText("Empleado no existe");
            lblEstado.setForeground(Color.RED);
        }
    }

    private void mostrarReporte(Empleado emp) {
        ReporteEmpleado reporte = controlador.consultarReporteEmpleado(emp.getId());

        if (reporte == null) {
            txtAreaReporte.setText("No hay reporte disponible para este empleado.\n\n"
                    + "Por favor, cree un reporte primero usando la opción 'Crear Reporte'.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════════════════════════════\n");
        sb.append("                    REPORTE DE EMPLEADO\n");
        sb.append("═══════════════════════════════════════════════════════════════\n\n");
        
        sb.append("INFORMACIÓN GENERAL:\n");
        sb.append("───────────────────────────────────────────────────────────────\n");
        sb.append(String.format("  ID:               %s\n", emp.getId()));
        sb.append(String.format("  Nombre:           %s\n", emp.getNombre()));
        sb.append(String.format("  Cargo:            %s\n", emp.getCargo()));
        sb.append(String.format("  Salario:          $%.2f\n", emp.getSalario()));
        
        if (emp instanceof EmpleadoPermanente) {
            EmpleadoPermanente empPerm = (EmpleadoPermanente) emp;
            sb.append(String.format("  Tipo:             Permanente\n"));
            sb.append(String.format("  Experiencia:      %d años\n", empPerm.getAñosExperiencia()));
        } else {
            sb.append(String.format("  Tipo:             Temporal\n"));
        }
        
        if (emp.getDepartamento() != null) {
            sb.append(String.format("  Departamento:     %s\n", emp.getDepartamento().getNombre()));
        } else {
            sb.append("  Departamento:     Sin asignar\n");
        }
        
        sb.append("\n");
        sb.append("DETALLES DEL REPORTE:\n");
        sb.append("───────────────────────────────────────────────────────────────\n");
        sb.append(String.format("  Código Reporte:   %s\n", reporte.getCodigoReporte()));
        sb.append(String.format("  Fecha Generación: %s\n", reporte.getFechaGeneracion()));
        sb.append(String.format("  Volumen Proyectos:%d\n", reporte.getVolumenProyectos()));
        sb.append(String.format("  Tasa de Éxito:    %.2f%%\n", reporte.getTasaExito()));
        
        sb.append("\n═══════════════════════════════════════════════════════════════\n");

        txtAreaReporte.setText(sb.toString());
        txtAreaReporte.setCaretPosition(0);
    }
}
