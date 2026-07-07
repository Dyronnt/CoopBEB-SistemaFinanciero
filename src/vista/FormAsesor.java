package vista;

import controlador.AsesorControlador;
import modelo.AsesorFinanciero;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class FormAsesor extends JFrame {

    private JTextField txtIdAsesor, txtNombre, txtApellido, txtEspecialidad, txtEmail, txtTelefono;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private AsesorControlador controlador = new AsesorControlador();

    public FormAsesor() {
        setTitle("Gestión de Asesores Financieros");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
        mostrarAsesores();
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(Color.WHITE);

        JPanel panelForm = new JPanel(new GridLayout(6, 2, 8, 8));
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Asesor Financiero"));

        txtIdAsesor     = new JTextField();
        txtNombre       = new JTextField();
        txtApellido     = new JTextField();
        txtEspecialidad = new JTextField();
        txtEmail        = new JTextField();
        txtTelefono     = new JTextField();

        panelForm.add(new JLabel("ID Asesor:"));    panelForm.add(txtIdAsesor);
        panelForm.add(new JLabel("Nombre:"));       panelForm.add(txtNombre);
        panelForm.add(new JLabel("Apellido:"));     panelForm.add(txtApellido);
        panelForm.add(new JLabel("Especialidad:")); panelForm.add(txtEspecialidad);
        panelForm.add(new JLabel("Email:"));        panelForm.add(txtEmail);
        panelForm.add(new JLabel("Teléfono:"));     panelForm.add(txtTelefono);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelBotones.setBackground(Color.WHITE);

        JButton btnGuardar    = crearBoton("Guardar",    new Color(39, 174, 96));
        JButton btnActualizar = crearBoton("Actualizar", new Color(52, 152, 219));
        JButton btnEliminar   = crearBoton("Eliminar",   new Color(192, 57, 43));
        JButton btnLimpiar    = crearBoton("Limpiar",    new Color(127, 140, 141));

        btnGuardar.addActionListener(e -> {
            String resultado = controlador.registrarAsesor(
                parsearInt(txtIdAsesor.getText()),
                txtNombre.getText().trim(),
                txtApellido.getText().trim(),
                txtEspecialidad.getText().trim(),
                txtEmail.getText().trim(),
                parsearLong(txtTelefono.getText())
            );
            mostrarMensaje(resultado);
            if (resultado.equals("OK")) { limpiar(); mostrarAsesores(); }
        });

        btnActualizar.addActionListener(e -> {
            String resultado = controlador.actualizarAsesor(
                parsearInt(txtIdAsesor.getText()),
                txtNombre.getText().trim(),
                txtApellido.getText().trim(),
                txtEspecialidad.getText().trim(),
                txtEmail.getText().trim(),
                parsearLong(txtTelefono.getText())
            );
            mostrarMensaje(resultado);
            if (resultado.equals("OK")) { limpiar(); mostrarAsesores(); }
        });

        btnEliminar.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "¿Eliminar asesor?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String resultado = controlador.eliminarAsesor(parsearInt(txtIdAsesor.getText()));
                mostrarMensaje(resultado);
                if (resultado.equals("OK")) { limpiar(); mostrarAsesores(); }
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

        String[] columnas = {"ID", "Nombre", "Apellido", "Especialidad", "Email", "Teléfono"};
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

    private void mostrarAsesores() {
        modeloTabla.setRowCount(0);
        List<AsesorFinanciero> lista = controlador.obtenerTodosLosAsesores();
        for (AsesorFinanciero a : lista) {
            modeloTabla.addRow(new Object[]{
                a.getIdAsesor(), a.getNombre(), a.getApellido(),
                a.getEspecialidad(), a.getEmail(), a.getTelefono()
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
            txtIdAsesor.setText(modeloTabla.getValueAt(fila, 0).toString());
            txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtApellido.setText(modeloTabla.getValueAt(fila, 2).toString());
            txtEspecialidad.setText(modeloTabla.getValueAt(fila, 3).toString());
            txtEmail.setText(modeloTabla.getValueAt(fila, 4).toString());
            txtTelefono.setText(modeloTabla.getValueAt(fila, 5).toString());
        }
    }

    private void limpiar() {
        txtIdAsesor.setText(""); txtNombre.setText("");
        txtApellido.setText(""); txtEspecialidad.setText("");
        txtEmail.setText(""); txtTelefono.setText("");
        tabla.clearSelection();
    }

    private int  parsearInt(String v)  { try { return Integer.parseInt(v.trim()); } catch (Exception e) { return 0; } }
    private long parsearLong(String v) { try { return Long.parseLong(v.trim());   } catch (Exception e) { return 0; } }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color); btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false); btn.setBorderPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}