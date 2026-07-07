package vista;

import controlador.ContratoControlador;
import modelo.Contrato;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

/**
 * Formulario de Gestión de Contratos
 * @author Dyron Torres
 */
public class FormContrato extends JFrame {

    private JTextField txtIdContrato, txtFechaInicio, txtFechaFin, txtIdCliente, txtIdProducto;
    private JComboBox<String> cmbEstado;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    private ContratoControlador controlador = new ContratoControlador();
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public FormContrato() {
        setTitle("Gestion de Contratos");
        setSize(850, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
        mostrarContratos();
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(Color.WHITE);

        // --- FORMULARIO ---
        JPanel panelForm = new JPanel(new GridLayout(6, 2, 8, 8));
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Contrato"));

        txtIdContrato  = new JTextField();
        txtFechaInicio = new JTextField();
        txtFechaFin    = new JTextField();
        txtIdCliente   = new JTextField();
        txtIdProducto  = new JTextField();
        cmbEstado      = new JComboBox<>(new String[]{"Vigente", "Vencido", "Cancelado", "En revision"});

        panelForm.add(new JLabel("ID Contrato:"));    panelForm.add(txtIdContrato);
        panelForm.add(new JLabel("Fecha Inicio (dd/MM/yyyy):")); panelForm.add(txtFechaInicio);
        panelForm.add(new JLabel("Fecha Fin (dd/MM/yyyy):"));    panelForm.add(txtFechaFin);
        panelForm.add(new JLabel("Estado:"));         panelForm.add(cmbEstado);
        panelForm.add(new JLabel("ID Cliente:"));     panelForm.add(txtIdCliente);
        panelForm.add(new JLabel("ID Producto:"));    panelForm.add(txtIdProducto);

        // --- BOTONES ---
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelBotones.setBackground(Color.WHITE);

        JButton btnGuardar    = crearBoton("Guardar",    new Color(39, 174, 96));
        JButton btnActualizar = crearBoton("Actualizar", new Color(52, 152, 219));
        JButton btnEliminar   = crearBoton("Eliminar",   new Color(192, 57, 43));
        JButton btnLimpiar    = crearBoton("Limpiar",    new Color(127, 140, 141));

        btnGuardar.addActionListener(e -> {
            String resultado = controlador.registrarContrato(
                parsearInt(txtIdContrato.getText()),
                txtFechaInicio.getText().trim(),
                txtFechaFin.getText().trim(),
                cmbEstado.getSelectedItem().toString(),
                parsearInt(txtIdCliente.getText()),
                parsearInt(txtIdProducto.getText())
            );
            mostrarMensaje(resultado);
            if (resultado.equals("OK")) { limpiar(); mostrarContratos(); }
        });

        btnActualizar.addActionListener(e -> {
            String resultado = controlador.actualizarContrato(
                parsearInt(txtIdContrato.getText()),
                txtFechaFin.getText().trim(),
                cmbEstado.getSelectedItem().toString()
            );
            mostrarMensaje(resultado);
            if (resultado.equals("OK")) { limpiar(); mostrarContratos(); }
        });

        btnEliminar.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "¿Eliminar contrato?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String resultado = controlador.eliminarContrato(parsearInt(txtIdContrato.getText()));
                mostrarMensaje(resultado);
                if (resultado.equals("OK")) { limpiar(); mostrarContratos(); }
            }
        });

        btnLimpiar.addActionListener(e -> limpiar());

        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(Color.WHITE);
        panelSuperior.add(panelForm, BorderLayout.CENTER);
        panelSuperior.add(panelBotones, BorderLayout.SOUTH);

        // --- TABLA ---
        String[] columnas = {"ID", "Fecha Inicio", "Fecha Fin", "Estado", "ID Cliente", "ID Producto"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.getSelectionModel().addListSelectionListener(e -> seleccionarFila());
        JScrollPane scroll = new JScrollPane(tabla);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(scroll, BorderLayout.CENTER);
        add(panelPrincipal);
    }

    private void mostrarContratos() {
        modeloTabla.setRowCount(0);
        List<Contrato> lista = controlador.obtenerTodosLosContratos();
        for (Contrato c : lista) {
            modeloTabla.addRow(new Object[]{
                c.getIdContrato(),
                c.getFechaInicio() != null ? sdf.format(c.getFechaInicio()) : "",
                c.getFechaFin()    != null ? sdf.format(c.getFechaFin())    : "",
                c.getEstado(),
                c.getIdCliente(),
                c.getIdProducto()
            });
        }
    }

    private void mostrarMensaje(String mensaje) {
        if (mensaje.equals("OK"))
            JOptionPane.showMessageDialog(this, "Operacion exitosa.");
        else
            JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            txtIdContrato.setText(modeloTabla.getValueAt(fila, 0).toString());
            txtFechaInicio.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtFechaFin.setText(modeloTabla.getValueAt(fila, 2).toString());
            cmbEstado.setSelectedItem(modeloTabla.getValueAt(fila, 3).toString());
            txtIdCliente.setText(modeloTabla.getValueAt(fila, 4).toString());
            txtIdProducto.setText(modeloTabla.getValueAt(fila, 5).toString());
        }
    }

    private void limpiar() {
        txtIdContrato.setText(""); txtFechaInicio.setText("");
        txtFechaFin.setText(""); txtIdCliente.setText(""); txtIdProducto.setText("");
        cmbEstado.setSelectedIndex(0);
        tabla.clearSelection();
    }

    private int parsearInt(String v) {
        try { return Integer.parseInt(v.trim()); } catch (Exception e) { return 0; }
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color); btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false); btn.setBorderPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}
