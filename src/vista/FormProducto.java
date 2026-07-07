package vista;

import controlador.ProductoFinancieroControlador;
import modelo.ProductoFinanciero;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */


public class FormProducto extends JFrame {

    private JTextField txtIdProducto, txtNombre, txtDescripcion, txtTasaInteres, txtRequisitos;
    private JComboBox<String> cmbTipo;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private ProductoFinancieroControlador controlador = new ProductoFinancieroControlador();

    public FormProducto() {
        setTitle("Gestión de Productos Financieros");
        setSize(820, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
        mostrarProductos();
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(Color.WHITE);

        JPanel panelForm = new JPanel(new GridLayout(6, 2, 8, 8));
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Producto Financiero"));

        txtIdProducto  = new JTextField();
        txtNombre      = new JTextField();
        txtDescripcion = new JTextField();
        txtTasaInteres = new JTextField();
        txtRequisitos  = new JTextField();
        cmbTipo        = new JComboBox<>(new String[]{"AHORRO", "CREDITO", "INVERSION"});

        panelForm.add(new JLabel("ID Producto:"));    panelForm.add(txtIdProducto);
        panelForm.add(new JLabel("Nombre:"));         panelForm.add(txtNombre);
        panelForm.add(new JLabel("Tipo:"));           panelForm.add(cmbTipo);
        panelForm.add(new JLabel("Descripción:"));    panelForm.add(txtDescripcion);
        panelForm.add(new JLabel("Tasa Interés %:")); panelForm.add(txtTasaInteres);
        panelForm.add(new JLabel("Requisitos:"));     panelForm.add(txtRequisitos);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelBotones.setBackground(Color.WHITE);

        JButton btnGuardar    = crearBoton("Guardar",    new Color(39, 174, 96));
        JButton btnActualizar = crearBoton("Actualizar", new Color(52, 152, 219));
        JButton btnEliminar   = crearBoton("Eliminar",   new Color(192, 57, 43));
        JButton btnLimpiar    = crearBoton("Limpiar",    new Color(127, 140, 141));

        btnGuardar.addActionListener(e -> {
            String resultado = controlador.registrarProducto(
                parsearInt(txtIdProducto.getText()),
                txtNombre.getText().trim(),
                cmbTipo.getSelectedItem().toString(),
                txtDescripcion.getText().trim(),
                parsearDouble(txtTasaInteres.getText()),
                txtRequisitos.getText().trim()
            );
            mostrarMensaje(resultado);
            if (resultado.equals("OK")) { limpiar(); mostrarProductos(); }
        });

        btnActualizar.addActionListener(e -> {
            String resultado = controlador.actualizarProducto(
                parsearInt(txtIdProducto.getText()),
                txtNombre.getText().trim(),
                cmbTipo.getSelectedItem().toString(),
                txtDescripcion.getText().trim(),
                parsearDouble(txtTasaInteres.getText()),
                txtRequisitos.getText().trim()
            );
            mostrarMensaje(resultado);
            if (resultado.equals("OK")) { limpiar(); mostrarProductos(); }
        });

        btnEliminar.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "¿Eliminar producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String resultado = controlador.eliminarProducto(parsearInt(txtIdProducto.getText()));
                mostrarMensaje(resultado);
                if (resultado.equals("OK")) { limpiar(); mostrarProductos(); }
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

        String[] columnas = {"ID", "Nombre", "Tipo", "Descripción", "Tasa %", "Requisitos"};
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

    private void mostrarProductos() {
        modeloTabla.setRowCount(0);
        List<ProductoFinanciero> lista = controlador.obtenerTodosLosProductos();
        for (ProductoFinanciero p : lista) {
            modeloTabla.addRow(new Object[]{
                p.getIdProducto(), p.getNombre(), p.getTipo(),
                p.getDescripcion(), p.getTasaInteres(), p.getRequisitos()
            });
        }
    }

    private void mostrarMensaje(String mensaje) {
        if (mensaje.equals("OK"))
            JOptionPane.showMessageDialog(this, "Operación exitosa.");
        else
            JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            txtIdProducto.setText(modeloTabla.getValueAt(fila, 0).toString());
            txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
            cmbTipo.setSelectedItem(modeloTabla.getValueAt(fila, 2).toString());
            txtDescripcion.setText(modeloTabla.getValueAt(fila, 3).toString());
            txtTasaInteres.setText(modeloTabla.getValueAt(fila, 4).toString());
            txtRequisitos.setText(modeloTabla.getValueAt(fila, 5).toString());
        }
    }

    private void limpiar() {
        txtIdProducto.setText(""); txtNombre.setText("");
        txtDescripcion.setText(""); txtTasaInteres.setText("");
        txtRequisitos.setText(""); cmbTipo.setSelectedIndex(0);
        tabla.clearSelection();
    }

    private int    parsearInt(String v)    { try { return Integer.parseInt(v.trim());   } catch (Exception e) { return 0; } }
    private double parsearDouble(String v) { try { return Double.parseDouble(v.trim()); } catch (Exception e) { return 0; } }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color); btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false); btn.setBorderPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}