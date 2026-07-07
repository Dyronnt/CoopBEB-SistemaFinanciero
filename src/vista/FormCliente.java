
package vista;

import controlador.ClienteControlador;
import modelo.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 *
 * @author Dyron Torres
 */

public class FormCliente extends JFrame {

    // Componentes visuales
    private JTextField txtId, txtNombre, txtApellido, txtDni, txtDireccion, txtTelefono, txtEmail;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    // Controlador
    private ClienteControlador controlador = new ClienteControlador();

    public FormCliente() {
        setTitle("Gestión de Clientes");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
        mostrarClientes();
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(Color.WHITE);

        // --- FORMULARIO ---
        JPanel panelForm = new JPanel(new GridLayout(7, 2, 8, 8));
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Cliente"));

        txtId        = new JTextField();
        txtNombre    = new JTextField();
        txtApellido  = new JTextField();
        txtDni       = new JTextField();
        txtDireccion = new JTextField();
        txtTelefono  = new JTextField();
        txtEmail     = new JTextField();

        panelForm.add(new JLabel("ID Cliente:"));  panelForm.add(txtId);
        panelForm.add(new JLabel("Nombre:"));      panelForm.add(txtNombre);
        panelForm.add(new JLabel("Apellido:"));    panelForm.add(txtApellido);
        panelForm.add(new JLabel("DNI:"));         panelForm.add(txtDni);
        panelForm.add(new JLabel("Dirección:"));   panelForm.add(txtDireccion);
        panelForm.add(new JLabel("Teléfono:"));    panelForm.add(txtTelefono);
        panelForm.add(new JLabel("Email:"));       panelForm.add(txtEmail);

        // --- BOTONES ---
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelBotones.setBackground(Color.WHITE);

        JButton btnGuardar    = crearBoton("Guardar",    new Color(39, 174, 96));
        JButton btnActualizar = crearBoton("Actualizar", new Color(52, 152, 219));
        JButton btnEliminar   = crearBoton("Eliminar",   new Color(192, 57, 43));
        JButton btnLimpiar    = crearBoton("Limpiar",    new Color(127, 140, 141));

        // La vista SOLO llama al controlador
        btnGuardar.addActionListener(e -> {
            String resultado = controlador.registrarCliente(
                parsearInt(txtId.getText()),
                txtNombre.getText().trim(),
                txtApellido.getText().trim(),
                parsearLong(txtDni.getText()),
                txtDireccion.getText().trim(),
                parsearLong(txtTelefono.getText()),
                txtEmail.getText().trim()
            );
            mostrarMensaje(resultado);
            if (resultado.equals("OK")) { limpiar(); mostrarClientes(); }
        });

        btnActualizar.addActionListener(e -> {
            String resultado = controlador.actualizarCliente(
                parsearInt(txtId.getText()),
                txtNombre.getText().trim(),
                txtApellido.getText().trim(),
                parsearLong(txtDni.getText()),
                txtDireccion.getText().trim(),
                parsearLong(txtTelefono.getText()),
                txtEmail.getText().trim()
            );
            mostrarMensaje(resultado);
            if (resultado.equals("OK")) { limpiar(); mostrarClientes(); }
        });

        btnEliminar.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "¿Eliminar cliente?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                String resultado = controlador.eliminarCliente(parsearInt(txtId.getText()));
                mostrarMensaje(resultado);
                if (resultado.equals("OK")) { limpiar(); mostrarClientes(); }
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
        String[] columnas = {"ID", "Nombre", "Apellido", "DNI", "Dirección", "Teléfono", "Email"};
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

    // La vista solo muestra los datos que le da el controlador
    private void mostrarClientes() {
        modeloTabla.setRowCount(0);
        List<Cliente> lista = controlador.obtenerTodosLosClientes();
        for (Cliente c : lista) {
            modeloTabla.addRow(new Object[]{
                c.getIdCliente(), c.getNombre(), c.getApellido(),
                c.getDni(), c.getDireccion(), c.getTelefono(), c.getEmail()
            });
        }
    }

    // La vista muestra el mensaje que le devuelve el controlador
    private void mostrarMensaje(String mensaje) {
        if (mensaje.equals("OK"))
            JOptionPane.showMessageDialog(this, "Operación exitosa.");
        else
            JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // La vista llena sus campos al seleccionar fila
    private void seleccionarFila() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            txtId.setText(modeloTabla.getValueAt(fila, 0).toString());
            txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
            txtApellido.setText(modeloTabla.getValueAt(fila, 2).toString());
            txtDni.setText(modeloTabla.getValueAt(fila, 3).toString());
            txtDireccion.setText(modeloTabla.getValueAt(fila, 4).toString());
            txtTelefono.setText(modeloTabla.getValueAt(fila, 5).toString());
            txtEmail.setText(modeloTabla.getValueAt(fila, 6).toString());
        }
    }

    private void limpiar() {
        txtId.setText(""); txtNombre.setText(""); txtApellido.setText("");
        txtDni.setText(""); txtDireccion.setText("");
        txtTelefono.setText(""); txtEmail.setText("");
        tabla.clearSelection();
    }

    // Helpers para parsear sin lanzar excepción en la vista
    private int  parsearInt(String valor)  { try { return Integer.parseInt(valor.trim()); } catch (Exception e) { return 0; } }
    private long parsearLong(String valor) { try { return Long.parseLong(valor.trim());   } catch (Exception e) { return 0; } }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color); btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false); btn.setBorderPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}