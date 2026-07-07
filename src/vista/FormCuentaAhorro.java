package vista;

import controlador.CuentaAhorroControlador;
import modelo.CuentaAhorro;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class FormCuentaAhorro extends JFrame {

    private JTextField txtIdCuenta, txtNumeroCuenta, txtSaldo, txtIdCliente;
    private JComboBox<String> cmbEstado;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private CuentaAhorroControlador controlador = new CuentaAhorroControlador();

    public FormCuentaAhorro() {
        setTitle("Gestión de Cuentas de Ahorro");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
        mostrarCuentas();
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(Color.WHITE);

        JPanel panelForm = new JPanel(new GridLayout(5, 2, 8, 8));
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos de Cuenta de Ahorro"));

        txtIdCuenta     = new JTextField();
        txtNumeroCuenta = new JTextField();
        txtSaldo        = new JTextField();
        txtIdCliente    = new JTextField();
        cmbEstado       = new JComboBox<>(new String[]{"ACTIVA", "INACTIVA", "BLOQUEADA"});

        panelForm.add(new JLabel("ID Cuenta:"));    panelForm.add(txtIdCuenta);
        panelForm.add(new JLabel("N° Cuenta:"));    panelForm.add(txtNumeroCuenta);
        panelForm.add(new JLabel("Saldo:"));        panelForm.add(txtSaldo);
        panelForm.add(new JLabel("Estado:"));       panelForm.add(cmbEstado);
        panelForm.add(new JLabel("ID Cliente:"));   panelForm.add(txtIdCliente);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelBotones.setBackground(Color.WHITE);

        JButton btnGuardar    = crearBoton("Guardar",    new Color(39, 174, 96));
        JButton btnActualizar = crearBoton("Actualizar", new Color(52, 152, 219));
        JButton btnEliminar   = crearBoton("Eliminar",   new Color(192, 57, 43));
        JButton btnLimpiar    = crearBoton("Limpiar",    new Color(127, 140, 141));

        btnGuardar.addActionListener(e -> {
            String resultado = controlador.registrarCuenta(
                parsearInt(txtIdCuenta.getText()),
                parsearLong(txtNumeroCuenta.getText()),
                parsearDouble(txtSaldo.getText()),
                cmbEstado.getSelectedItem().toString(),
                parsearInt(txtIdCliente.getText())
            );
            mostrarMensaje(resultado);
            if (resultado.equals("OK")) { limpiar(); mostrarCuentas(); }
        });

        btnActualizar.addActionListener(e -> {
            String resultado = controlador.actualizarCuenta(
                parsearInt(txtIdCuenta.getText()),
                parsearDouble(txtSaldo.getText()),
                cmbEstado.getSelectedItem().toString()
            );
            mostrarMensaje(resultado);
            if (resultado.equals("OK")) { limpiar(); mostrarCuentas(); }
        });

        btnEliminar.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "¿Eliminar cuenta?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String resultado = controlador.eliminarCuenta(parsearInt(txtIdCuenta.getText()));
                mostrarMensaje(resultado);
                if (resultado.equals("OK")) { limpiar(); mostrarCuentas(); }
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

        String[] columnas = {"ID", "N° Cuenta", "Saldo", "Fecha Apertura", "Estado", "ID Cliente"};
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

    private void mostrarCuentas() {
        modeloTabla.setRowCount(0);
        List<CuentaAhorro> lista = controlador.obtenerTodasLasCuentas();
        for (CuentaAhorro ca : lista) {
            modeloTabla.addRow(new Object[]{
                ca.getIdCuenta(), ca.getNumeroCuenta(), ca.getSaldo(),
                ca.getFechaApertura(), ca.getEstado(), ca.getIdCliente()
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
            txtIdCuenta.setText(modeloTabla.getValueAt(fila, 0).toString());
            txtNumeroCuenta.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtSaldo.setText(modeloTabla.getValueAt(fila, 2).toString());
            cmbEstado.setSelectedItem(modeloTabla.getValueAt(fila, 4).toString());
            txtIdCliente.setText(modeloTabla.getValueAt(fila, 5).toString());
        }
    }

    private void limpiar() {
        txtIdCuenta.setText(""); txtNumeroCuenta.setText("");
        txtSaldo.setText(""); txtIdCliente.setText("");
        cmbEstado.setSelectedIndex(0); tabla.clearSelection();
    }

    private int    parsearInt(String v)    { try { return Integer.parseInt(v.trim());  } catch (Exception e) { return 0; } }
    private long   parsearLong(String v)   { try { return Long.parseLong(v.trim());    } catch (Exception e) { return 0; } }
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