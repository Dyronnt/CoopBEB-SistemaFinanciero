package vista;

import controlador.TransaccionControlador;
import modelo.Transaccion;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class FormTransaccion extends JFrame {

    private JTextField txtIdTransaccion, txtMonto, txtDescripcion, txtIdCuenta;
    private JComboBox<String> cmbTipo;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private TransaccionControlador controlador = new TransaccionControlador();

    public FormTransaccion() {
        setTitle("Gestión de Transacciones");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
        mostrarTransacciones();
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(Color.WHITE);

        JPanel panelForm = new JPanel(new GridLayout(5, 2, 8, 8));
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos de Transacción"));

        txtIdTransaccion = new JTextField();
        txtMonto         = new JTextField();
        txtDescripcion   = new JTextField();
        txtIdCuenta      = new JTextField();
        cmbTipo          = new JComboBox<>(new String[]{"DEPOSITO", "RETIRO", "TRANSFERENCIA"});

        panelForm.add(new JLabel("ID Transacción:")); panelForm.add(txtIdTransaccion);
        panelForm.add(new JLabel("Tipo:"));           panelForm.add(cmbTipo);
        panelForm.add(new JLabel("Monto:"));          panelForm.add(txtMonto);
        panelForm.add(new JLabel("Descripción:"));    panelForm.add(txtDescripcion);
        panelForm.add(new JLabel("ID Cuenta:"));      panelForm.add(txtIdCuenta);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelBotones.setBackground(Color.WHITE);

        JButton btnGuardar  = crearBoton("Guardar",  new Color(39, 174, 96));
        JButton btnEliminar = crearBoton("Eliminar", new Color(192, 57, 43));
        JButton btnLimpiar  = crearBoton("Limpiar",  new Color(127, 140, 141));

        btnGuardar.addActionListener(e -> {
            String resultado = controlador.registrarTransaccion(
                parsearInt(txtIdTransaccion.getText()),
                cmbTipo.getSelectedItem().toString(),
                parsearDouble(txtMonto.getText()),
                txtDescripcion.getText().trim(),
                parsearInt(txtIdCuenta.getText())
            );
            mostrarMensaje(resultado);
            if (resultado.equals("OK")) { limpiar(); mostrarTransacciones(); }
        });

        btnEliminar.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "¿Eliminar transacción?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String resultado = controlador.eliminarTransaccion(parsearInt(txtIdTransaccion.getText()));
                mostrarMensaje(resultado);
                if (resultado.equals("OK")) { limpiar(); mostrarTransacciones(); }
            }
        });

        btnLimpiar.addActionListener(e -> limpiar());

        panelBotones.add(btnGuardar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(Color.WHITE);
        panelSuperior.add(panelForm, BorderLayout.CENTER);
        panelSuperior.add(panelBotones, BorderLayout.SOUTH);

        String[] columnas = {"ID", "Tipo", "Monto", "Fecha", "Descripción", "ID Cuenta"};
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

    private void mostrarTransacciones() {
        modeloTabla.setRowCount(0);
        List<Transaccion> lista = controlador.obtenerTodasLasTransacciones();
        for (Transaccion t : lista) {
            modeloTabla.addRow(new Object[]{
                t.getIdTransaccion(), t.getTipo(), t.getMonto(),
                t.getFecha(), t.getDescripcion(), t.getIdCuenta()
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
            txtIdTransaccion.setText(modeloTabla.getValueAt(fila, 0).toString());
            cmbTipo.setSelectedItem(modeloTabla.getValueAt(fila, 1).toString());
            txtMonto.setText(modeloTabla.getValueAt(fila, 2).toString());
            txtDescripcion.setText(modeloTabla.getValueAt(fila, 4).toString());
            txtIdCuenta.setText(modeloTabla.getValueAt(fila, 5).toString());
        }
    }

    private void limpiar() {
        txtIdTransaccion.setText(""); txtMonto.setText("");
        txtDescripcion.setText(""); txtIdCuenta.setText("");
        cmbTipo.setSelectedIndex(0); tabla.clearSelection();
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