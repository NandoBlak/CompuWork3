package view;

import CompuWork3.Controlador;
import CompuWork3.Departamento;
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
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class ModificarDepartamento extends JDialog {

    private static final Color COLOR_HEADER = new Color(51, 255, 204);
    private static final Color COLOR_BODY = new Color(255, 204, 255);
    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 16);

    private final Controlador controlador;

    private JTextField txtId;
    private JLabel lblEstado;
    private JTextField txtNombre;
    private JTextField txtUbicacion;
    private JTextField txtGerente;
    private Departamento departamentoActual;

    public ModificarDepartamento(Frame parent, boolean modal, Controlador controlador) {
        super(parent, modal);
        this.controlador = controlador;
        initComponents();
        setLocationRelativeTo(parent);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        setTitle("Modificar Departamento");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        setPreferredSize(new Dimension(520, 400));
        getContentPane().setLayout(new BorderLayout());

        getContentPane().add(crearHeader("Modificar Departamento"), BorderLayout.NORTH);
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
            public void insertUpdate(DocumentEvent e) { buscarDepartamento(); }
            public void removeUpdate(DocumentEvent e) { buscarDepartamento(); }
            public void changedUpdate(DocumentEvent e) { buscarDepartamento(); }
        });

        lblEstado = new JLabel("");
        lblEstado.setFont(FONT_LABEL);

        txtNombre = crearCampoTexto();
        txtUbicacion = crearCampoTexto();
        txtGerente = crearCampoTexto();
        
        deshabilitarCampos();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;

        panel.add(crearEtiqueta("ID Departamento:"), gbc);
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
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(crearEtiqueta("Nombre:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtNombre, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(crearEtiqueta("Ubicación:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtUbicacion, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(crearEtiqueta("Gerente:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtGerente, gbc);

        return panel;
    }

    private JPanel crearFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        panel.setBackground(COLOR_BODY);

        JButton btnCancelar = crearBoton("Cancelar");
        JButton btnGuardar = crearBoton("Guardar cambios");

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

    private void buscarDepartamento() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            lblEstado.setText("");
            lblEstado.setForeground(Color.BLACK);
            departamentoActual = null;
            limpiarCampos();
            deshabilitarCampos();
            return;
        }

        departamentoActual = controlador.buscarDepartamentoPorId(id);
        if (departamentoActual != null) {
            lblEstado.setText("Departamento encontrado");
            lblEstado.setForeground(new Color(0, 150, 0));
            txtNombre.setText(departamentoActual.getNombre());
            txtUbicacion.setText(departamentoActual.getUbicacion());
            txtGerente.setText(departamentoActual.getGerente());
            habilitarCampos();
        } else {
            lblEstado.setText("Departamento no existe");
            lblEstado.setForeground(Color.RED);
            limpiarCampos();
            deshabilitarCampos();
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtUbicacion.setText("");
        txtGerente.setText("");
    }

    private void deshabilitarCampos() {
        txtNombre.setEnabled(false);
        txtUbicacion.setEnabled(false);
        txtGerente.setEnabled(false);
    }

    private void habilitarCampos() {
        txtNombre.setEnabled(true);
        txtUbicacion.setEnabled(true);
        txtGerente.setEnabled(true);
    }

    private void guardarCambios() {
        if (departamentoActual == null) {
            JOptionPane.showMessageDialog(this, "Primero busque un departamento válido", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombre = txtNombre.getText().trim();
        String ubicacion = txtUbicacion.getText().trim();
        String gerente = txtGerente.getText().trim();

        if (nombre.isEmpty() || ubicacion.isEmpty() || gerente.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean actualizado = controlador.actualizarDepartamento(departamentoActual.getId(), nombre, ubicacion, gerente);
        if (actualizado) {
            JOptionPane.showMessageDialog(this, "Departamento actualizado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            txtId.setText("");
            lblEstado.setText("");
            departamentoActual = null;
            deshabilitarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "No fue posible actualizar el departamento", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}
