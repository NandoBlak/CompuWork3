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

public class EliminarDepartamento extends JDialog {

    private static final Color COLOR_HEADER = new Color(51, 255, 204);
    private static final Color COLOR_BODY = new Color(255, 204, 255);
    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 16);

    private final Controlador controlador;
    private JTextField txtId;
    private JLabel lblEstado;
    private JLabel lblInfo;
    private Departamento departamentoActual;

    public EliminarDepartamento(Frame parent, boolean modal, Controlador controlador) {
        super(parent, modal);
        this.controlador = controlador;
        initComponents();
        setLocationRelativeTo(parent);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        setTitle("Eliminar Departamento");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        setPreferredSize(new Dimension(500, 300));
        getContentPane().setLayout(new BorderLayout());

        getContentPane().add(crearHeader("Eliminar Departamento"), BorderLayout.NORTH);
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
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 20, 30));

        txtId = new JTextField(20);
        txtId.setFont(FONT_LABEL);
        txtId.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(201, 161, 201)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        txtId.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { buscarDepartamento(); }
            public void removeUpdate(DocumentEvent e) { buscarDepartamento(); }
            public void changedUpdate(DocumentEvent e) { buscarDepartamento(); }
        });

        lblEstado = new JLabel("");
        lblEstado.setFont(FONT_LABEL);

        lblInfo = new JLabel("");
        lblInfo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblInfo.setForeground(new Color(100, 100, 100));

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

        gbc.gridy++;
        panel.add(lblInfo, gbc);

        return panel;
    }

    private JPanel crearFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        panel.setBackground(COLOR_BODY);

        JButton btnCancelar = crearBoton("Cancelar");
        JButton btnEliminar = crearBoton("Eliminar");

        btnCancelar.addActionListener(e -> dispose());
        btnEliminar.addActionListener(e -> eliminarDepartamento());

        panel.add(btnCancelar);
        panel.add(btnEliminar);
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
        return boton;
    }

    private void buscarDepartamento() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            lblEstado.setText("");
            lblInfo.setText("");
            departamentoActual = null;
            return;
        }

        departamentoActual = controlador.buscarDepartamentoPorId(id);
        if (departamentoActual != null) {
            lblEstado.setText("Departamento encontrado");
            lblEstado.setForeground(new Color(0, 150, 0));
            lblInfo.setText("Nombre: " + departamentoActual.getNombre() + 
                          " | Ubicación: " + departamentoActual.getUbicacion());
        } else {
            lblEstado.setText("Departamento no existe");
            lblEstado.setForeground(Color.RED);
            lblInfo.setText("");
        }
    }

    private void eliminarDepartamento() {
        if (departamentoActual == null) {
            JOptionPane.showMessageDialog(this, "Primero busque un departamento válido", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Desea eliminar el departamento " + departamentoActual.getNombre() + "?",
                "Confirmación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (respuesta == JOptionPane.YES_OPTION) {
            boolean eliminado = controlador.eliminarDepartamento(departamentoActual.getId());
            if (eliminado) {
                JOptionPane.showMessageDialog(this, "Departamento eliminado", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                txtId.setText("");
                lblEstado.setText("");
                lblInfo.setText("");
                departamentoActual = null;
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar el departamento", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

}
