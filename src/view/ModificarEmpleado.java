package view;

import CompuWork3.Controlador;
import CompuWork3.Departamento;
import CompuWork3.Empleado;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class ModificarEmpleado extends JDialog {

    private static final Color COLOR_HEADER = new Color(51, 255, 204);
    private static final Color COLOR_BODY = new Color(255, 204, 255);
    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 16);

    private final Controlador controlador;

    private JTextField txtId;
    private JLabel lblEstado;
    private JTextField txtNombre;
    private JTextField txtCargo;
    private JTextField txtSalario;
    private JSpinner spExperiencia;
    private JComboBox<Departamento> comboDepartamento;
    private Empleado empleadoActual;

    public ModificarEmpleado(Frame parent, boolean modal, Controlador controlador) {
        super(parent, modal);
        this.controlador = controlador;
        initComponents();
        setLocationRelativeTo(parent);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        setTitle("Modificar Empleado");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        setPreferredSize(new Dimension(560, 480));
        getContentPane().setLayout(new BorderLayout());

        getContentPane().add(crearHeader("Modificar Empleado"), BorderLayout.NORTH);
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

        txtId = crearCampoTexto();
        txtId.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { buscarEmpleado(); }
            public void removeUpdate(DocumentEvent e) { buscarEmpleado(); }
            public void changedUpdate(DocumentEvent e) { buscarEmpleado(); }
        });

        lblEstado = new JLabel("");
        lblEstado.setFont(FONT_LABEL);

        txtNombre = crearCampoTexto();
        txtCargo = crearCampoTexto();
        txtSalario = crearCampoTexto();
        spExperiencia = new JSpinner(new SpinnerNumberModel(0, 0, 60, 1));
        spExperiencia.setFont(FONT_LABEL);

        comboDepartamento = new JComboBox<>();
        comboDepartamento.setFont(FONT_LABEL);
        comboDepartamento.setRenderer(new DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value == null) {
                    setText("Sin departamento");
                } else if (value instanceof Departamento departamento) {
                    setText(departamento.toString());
                }
                return this;
            }
        });
        
        cargarDepartamentos();
        deshabilitarCampos();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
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
        gbc.gridwidth = 1;

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        panel.add(crearEtiqueta("Nombre:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtNombre, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(crearEtiqueta("Cargo:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtCargo, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(crearEtiqueta("Salario:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtSalario, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(crearEtiqueta("Años experiencia:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(spExperiencia, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(crearEtiqueta("Departamento:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(comboDepartamento, gbc);

        return panel;
    }

    private JPanel crearFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        panel.setBackground(COLOR_BODY);

        JButton btnCancelar = crearBoton("Cancelar");
        JButton btnGuardar = crearBoton("Guardar");

        btnCancelar.addActionListener(e -> dispose());
        btnGuardar.addActionListener(e -> guardarCambios());

        panel.add(btnCancelar);
        panel.add(btnGuardar);
        return panel;
    }

    private JTextField crearCampoTexto() {
        JTextField textField = new JTextField(20);
        textField.setFont(FONT_LABEL);
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(201, 161, 201)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        return textField;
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
        return boton;
    }

    private void cargarDepartamentos() {
        comboDepartamento.removeAllItems();
        comboDepartamento.addItem(null);
        controlador.getDepartamentos().forEach(comboDepartamento::addItem);
    }

    private void buscarEmpleado() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            lblEstado.setText("");
            lblEstado.setForeground(Color.BLACK);
            empleadoActual = null;
            limpiarCampos();
            deshabilitarCampos();
            return;
        }

        empleadoActual = controlador.buscarEmpleadoPorId(id);
        if (empleadoActual != null) {
            lblEstado.setText("Empleado encontrado");
            lblEstado.setForeground(new Color(0, 150, 0));
            txtNombre.setText(empleadoActual.getNombre());
            txtCargo.setText(empleadoActual.getCargo());
            txtSalario.setText(Double.toString(empleadoActual.getSalario()));
            spExperiencia.setValue((int) empleadoActual.getAñosExperiencia());
            
            Departamento dept = empleadoActual.getDepartamento();
            if (dept == null) {
                comboDepartamento.setSelectedItem(null);
            } else {
                comboDepartamento.setSelectedItem(dept);
            }
            habilitarCampos();
        } else {
            lblEstado.setText("Empleado no existe");
            lblEstado.setForeground(Color.RED);
            limpiarCampos();
            deshabilitarCampos();
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtCargo.setText("");
        txtSalario.setText("");
        spExperiencia.setValue(0);
        if (comboDepartamento.getItemCount() > 0) {
            comboDepartamento.setSelectedIndex(0);
        }
    }

    private void deshabilitarCampos() {
        txtNombre.setEnabled(false);
        txtCargo.setEnabled(false);
        txtSalario.setEnabled(false);
        spExperiencia.setEnabled(false);
        comboDepartamento.setEnabled(false);
    }

    private void habilitarCampos() {
        txtNombre.setEnabled(true);
        txtCargo.setEnabled(true);
        txtSalario.setEnabled(true);
        spExperiencia.setEnabled(true);
        comboDepartamento.setEnabled(true);
    }

    private void guardarCambios() {
        if (empleadoActual == null) {
            JOptionPane.showMessageDialog(this, "Primero busque un empleado válido", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombre = txtNombre.getText().trim();
        String cargo = txtCargo.getText().trim();
        String salarioTexto = txtSalario.getText().trim();
        int experiencia = (Integer) spExperiencia.getValue();
        Departamento departamento = (Departamento) comboDepartamento.getSelectedItem();

        if (nombre.isEmpty() || cargo.isEmpty() || salarioTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double salario;
        try {
            salario = Double.parseDouble(salarioTexto);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese un salario válido", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean actualizado = controlador.actualizarEmpleado(
                empleadoActual.getId(),
                nombre,
                cargo,
                salario,
                (byte) Math.max(0, Math.min(100, experiencia)),
                departamento
        );

        if (actualizado) {
            JOptionPane.showMessageDialog(this, "Empleado actualizado", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            txtId.setText("");
            lblEstado.setText("");
            empleadoActual = null;
            deshabilitarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo actualizar el empleado", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}
