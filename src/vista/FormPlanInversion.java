package vista;

import controlador.PlanInversionControlador;
import modelo.PlanInversion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Formulario de Gestión de Planes de Inversión
 * @author Dyron Torres
 */
public class FormPlanInversion extends JFrame {

    private JTextField txtIdPlan, txtNombrePlan, txtTasaInteres, txtPlazoMeses, txtMontoMinimo, txtIdCliente;
    private JComboBox<String> cmbEstado;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    private PlanInversionControlador controlador = new PlanInversionControlador();

    public FormPlanInversion() {
        setTitle("Gestion de Planes de Inversion");
        setSize(900, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
        mostrarPlanes();
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(Color.WHITE);

        // --- FORMULARIO ---
        JPanel panelForm = new JPanel(new GridLayout(7, 2, 8, 8));
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Plan de Inversion"));

        txtIdPlan      = new JTextField();
        txtNombrePlan  = new JTextField();
        txtTasaInteres = new JTextField();
        txtPlazoMeses  = new JTextField();
        txtMontoMinimo = new JTextField();
        txtIdCliente   = new JTextField();
        cmbEstado      = new JComboBox<>(new String[]{"Activo", "Inactivo", "Suspendido", "Finalizado"});

        panelForm.add(new JLabel("ID Plan:"));          panelForm.add(txtIdPlan);
        panelForm.add(new JLabel("Nombre del Plan:"));  panelForm.add(txtNombrePlan);
        panelForm.add(new JLabel("Tasa de Interes (%):")); panelForm.add(txtTasaInteres);
        panelForm.add(new JLabel("Plazo (meses):"));    panelForm.add(txtPlazoMeses);
        panelForm.add(new JLabel("Monto Minimo (S/):")); panelForm.add(txtMontoMinimo);
        panelForm.add(new JLabel("Estado:"));            panelForm.add(cmbEstado);
        panelForm.add(new JLabel("ID Cliente:"));        panelForm.add(txtIdCliente);

        // --- BOTONES ---
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelBotones.setBackground(Color.WHITE);

        JButton btnGuardar    = crearBoton("Guardar",    new Color(39, 174, 96));
        JButton btnActualizar = crearBoton("Actualizar", new Color(52, 152, 219));
        JButton btnEliminar   = crearBoton("Eliminar",   new Color(192, 57, 43));
        JButton btnLimpiar    = crearBoton("Limpiar",    new Color(127, 140, 141));

        btnGuardar.addActionListener(e -> {
            String resultado = controlador.registrarPlan(
                parsearInt(txtIdPlan.getText()),
                txtNombrePlan.getText().trim(),
                parsearDouble(txtTasaInteres.getText()),
                parsearInt(txtPlazoMeses.getText()),
                parsearDouble(txtMontoMinimo.getText()),
                cmbEstado.getSelectedItem().toString(),
                parsearInt(txtIdCliente.getText())
            );
            mostrarMensaje(resultado);
            if (resultado.equals("OK")) { limpiar(); mostrarPlanes(); }
        });

        btnActualizar.addActionListener(e -> {
            String resultado = controlador.actualizarPlan(
                parsearInt(txtIdPlan.getText()),
                txtNombrePlan.getText().trim(),
                parsearDouble(txtTasaInteres.getText()),
                parsearInt(txtPlazoMeses.getText()),
                parsearDouble(txtMontoMinimo.getText()),
                cmbEstado.getSelectedItem().toString()
            );
            mostrarMensaje(resultado);
            if (resultado.equals("OK")) { limpiar(); mostrarPlanes(); }
        });

        btnEliminar.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "¿Eliminar plan de inversion?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String resultado = controlador.eliminarPlan(parsearInt(txtIdPlan.getText()));
                mostrarMensaje(resultado);
                if (resultado.equals("OK")) { limpiar(); mostrarPlanes(); }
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
        String[] columnas = {"ID", "Nombre Plan", "Tasa (%)", "Plazo (meses)", "Monto Min. (S/)", "Estado", "ID Cliente"};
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

    private void mostrarPlanes() {
        modeloTabla.setRowCount(0);
        List<PlanInversion> lista = controlador.obtenerTodosLosPlanes();
        for (PlanInversion p : lista) {
            modeloTabla.addRow(new Object[]{
                p.getIdPlan(), p.getNombrePlan(), p.getTasaInteres(),
                p.getPlazoMeses(), p.getMontoMinimo(), p.getEstado(), p.getIdCliente()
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
            txtIdPlan.setText(modeloTabla.getValueAt(fila, 0).toString());
            txtNombrePlan.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtTasaInteres.setText(modeloTabla.getValueAt(fila, 2).toString());
            txtPlazoMeses.setText(modeloTabla.getValueAt(fila, 3).toString());
            txtMontoMinimo.setText(modeloTabla.getValueAt(fila, 4).toString());
            cmbEstado.setSelectedItem(modeloTabla.getValueAt(fila, 5).toString());
            txtIdCliente.setText(modeloTabla.getValueAt(fila, 6).toString());
        }
    }

    private void limpiar() {
        txtIdPlan.setText(""); txtNombrePlan.setText(""); txtTasaInteres.setText("");
        txtPlazoMeses.setText(""); txtMontoMinimo.setText(""); txtIdCliente.setText("");
        cmbEstado.setSelectedIndex(0);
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
