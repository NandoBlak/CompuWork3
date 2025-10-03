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
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

public class CrearReporteDepartamento extends JDialog {

    private static final Color COLOR_HEADER = new Color(51, 255, 204);
    private static final Color COLOR_BODY = new Color(255, 204, 255);
    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 16);

    private final Controlador controlador;

    private JComboBox<Departamento> comboDepartamentos;
    private JSpinner spVolumen;
    private JSpinner spTasaExito;

    public CrearReporteDepartamento(Frame parent, boolean modal, Controlador controlador) {
        super(parent, modal);
        this.controlador = controlador;
        initComponents();
        setLocationRelativeTo(parent);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        setTitle("Crear Reporte de Departamento");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        setPreferredSize(new Dimension(520, 320));
        getContentPane().setLayout(new BorderLayout());

        getContentPane().add(crearHeader("Crear Reporte - Departamento"), BorderLayout.NORTH);
        getContentPane().add(crearCuerpo(), BorderLayout.CENTER);
        getContentPane().add(crearFooter(), BorderLayout.SOUTH);

        cargarDepartamentos();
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
        panel.setBorder(BorderFactory.createEmptyBorder(25, 35, 15, 35));

        comboDepartamentos = new JComboBox<>();
        comboDepartamentos.setFont(FONT_LABEL);

        spVolumen = new JSpinner(new SpinnerNumberModel(0, 0, 10_000, 1));
        spVolumen.setFont(FONT_LABEL);

        spTasaExito = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 100.0, 0.1));
        spTasaExito.setFont(FONT_LABEL);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;

        panel.add(crearEtiqueta("Departamento:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panel.add(comboDepartamentos, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(crearEtiqueta("Volumen de proyectos:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(spVolumen, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(crearEtiqueta("Tasa de éxito (%):"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(spTasaExito, gbc);

        return panel;
    }

    private JPanel crearFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        panel.setBackground(COLOR_BODY);

        JButton btnRefrescar = crearBoton("Refrescar");
        JButton btnCancelar = crearBoton("Cancelar");
        JButton btnGuardar = crearBoton("Guardar");

        btnRefrescar.addActionListener(e -> cargarDepartamentos());
        btnCancelar.addActionListener(e -> dispose());
        btnGuardar.addActionListener(e -> guardarReporte());

        panel.add(btnRefrescar);
        panel.add(btnCancelar);
        panel.add(btnGuardar);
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

    private void cargarDepartamentos() {
        comboDepartamentos.removeAllItems();
        controlador.getDepartamentos().forEach(comboDepartamentos::addItem);
    }

    private void guardarReporte() {
        Departamento seleccionado = (Departamento) comboDepartamentos.getSelectedItem();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un departamento", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int volumen = (Integer) spVolumen.getValue();
        double tasa = (Double) spTasaExito.getValue();

        boolean creado = controlador.crearReporteDepartamento(seleccionado.getId(), volumen, (float) tasa);
        if (creado) {
            JOptionPane.showMessageDialog(this, "Reporte registrado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo registrar el reporte", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}
