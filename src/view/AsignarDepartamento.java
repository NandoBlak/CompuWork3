package view;

import CompuWork3.Controlador;
import CompuWork3.Departamento;
import CompuWork3.Empleado;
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
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class AsignarDepartamento extends JDialog {

    private static final Color COLOR_HEADER = new Color(51, 255, 204);
    private static final Color COLOR_BODY = new Color(255, 204, 255);
    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 16);

    private final Controlador controlador;
    private JTextField txtIdEmpleado;
    private JTextField txtIdDepartamento;
    private JLabel lblEstadoEmpleado;
    private JLabel lblEstadoDepartamento;
    private JLabel lblInfoEmpleado;
    private JLabel lblInfoDepartamento;
    private Empleado empleadoActual;
    private Departamento departamentoActual;

    public AsignarDepartamento(Frame parent, boolean modal, Controlador controlador) {
        super(parent, modal);
        this.controlador = controlador;
        initComponents();
        setLocationRelativeTo(parent);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        setTitle("Asignar Departamento");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        setPreferredSize(new Dimension(550, 400));
        getContentPane().setLayout(new BorderLayout());

        getContentPane().add(crearHeader("Asignar Departamento"), BorderLayout.NORTH);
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
        panel.setBorder(BorderFactory.createEmptyBorder(20, 35, 10, 35));

        txtIdEmpleado = new JTextField(20);
        txtIdEmpleado.setFont(FONT_LABEL);
        txtIdEmpleado.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 204, 204)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        txtIdEmpleado.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { buscarEmpleado(); }
            public void removeUpdate(DocumentEvent e) { buscarEmpleado(); }
            public void changedUpdate(DocumentEvent e) { buscarEmpleado(); }
        });

        lblEstadoEmpleado = new JLabel("");
        lblEstadoEmpleado.setFont(FONT_LABEL);

        lblInfoEmpleado = new JLabel("");
        lblInfoEmpleado.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblInfoEmpleado.setForeground(new Color(100, 100, 100));

        txtIdDepartamento = new JTextField(20);
        txtIdDepartamento.setFont(FONT_LABEL);
        txtIdDepartamento.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(201, 161, 201)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        txtIdDepartamento.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { buscarDepartamento(); }
            public void removeUpdate(DocumentEvent e) { buscarDepartamento(); }
            public void changedUpdate(DocumentEvent e) { buscarDepartamento(); }
        });

        lblEstadoDepartamento = new JLabel("");
        lblEstadoDepartamento.setFont(FONT_LABEL);

        lblInfoDepartamento = new JLabel("");
        lblInfoDepartamento.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblInfoDepartamento.setForeground(new Color(100, 100, 100));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;

        panel.add(crearEtiqueta("ID Empleado:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panel.add(txtIdEmpleado, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(lblEstadoEmpleado, gbc);

        gbc.gridy++;
        panel.add(lblInfoEmpleado, gbc);

        gbc.gridy++;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.gridx = 0;
        gbc.insets = new Insets(20, 10, 8, 10);
        panel.add(crearEtiqueta("ID Departamento:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panel.add(txtIdDepartamento, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(8, 10, 8, 10);
        panel.add(lblEstadoDepartamento, gbc);

        gbc.gridy++;
        panel.add(lblInfoDepartamento, gbc);

        return panel;
    }

    private JPanel crearFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        panel.setBackground(COLOR_BODY);

        JButton btnCancelar = crearBoton("Cancelar");
        JButton btnAsignar = crearBoton("Asignar");

        btnCancelar.addActionListener(e -> dispose());
        btnAsignar.addActionListener(e -> asignar());

        panel.add(btnCancelar);
        panel.add(btnAsignar);
        return panel;
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(FONT_LABEL);
        return label;
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(COLOR_HEADER);
        boton.setFont(FONT_LABEL);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }

    private void buscarEmpleado() {
        String idTexto = txtIdEmpleado.getText().trim();
        empleadoActual = null;
        lblEstadoEmpleado.setText("");
        lblInfoEmpleado.setText("");

        if (idTexto.isEmpty()) {
            return;
        }

        String id = idTexto;
        Empleado emp = controlador.buscarEmpleadoPorId(id);
        
        if (emp != null) {
            empleadoActual = emp;
            lblEstadoEmpleado.setText("Empleado encontrado");
            lblEstadoEmpleado.setForeground(new Color(0, 150, 0));
            
            String tipo = emp instanceof CompuWork3.EmpleadoPermanente ? "Permanente" : "Temporal";
            String info = String.format("Nombre: %s | Cargo: %s | Tipo: %s", 
                                      emp.getNombre(), emp.getCargo(), tipo);
            lblInfoEmpleado.setText(info);
        } else {
            lblEstadoEmpleado.setText("Empleado no existe");
            lblEstadoEmpleado.setForeground(Color.RED);
        }
    }

    private void buscarDepartamento() {
        String idTexto = txtIdDepartamento.getText().trim();
        departamentoActual = null;
        lblEstadoDepartamento.setText("");
        lblInfoDepartamento.setText("");

        if (idTexto.isEmpty()) {
            return;
        }

        String id = idTexto;
        Departamento dept = controlador.buscarDepartamentoPorId(id);
        
        if (dept != null) {
            departamentoActual = dept;
            lblEstadoDepartamento.setText("Departamento encontrado");
            lblEstadoDepartamento.setForeground(new Color(0, 150, 0));
            
            String info = String.format("Nombre: %s | Ubicación: %s", 
                                      dept.getNombre(), dept.getUbicacion());
            lblInfoDepartamento.setText(info);
        } else {
            lblEstadoDepartamento.setText("Departamento no existe");
            lblEstadoDepartamento.setForeground(Color.RED);
        }
    }

    private void asignar() {
        if (empleadoActual == null || departamentoActual == null) {
            JOptionPane.showMessageDialog(this, 
                    "Debe buscar y encontrar un empleado y un departamento válidos.", 
                    "Error", 
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean asignado = controlador.asignarEmpleadoADepartamento(
                empleadoActual.getId(), 
                departamentoActual.getId()
        );
        
        if (asignado) {
            JOptionPane.showMessageDialog(this, 
                    String.format("Empleado '%s' asignado al departamento '%s'", 
                                empleadoActual.getNombre(), 
                                departamentoActual.getNombre()),
                    "Éxito", 
                    JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, 
                    "No se pudo asignar. Verifique que el empleado no esté ya asignado.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }
    }

}