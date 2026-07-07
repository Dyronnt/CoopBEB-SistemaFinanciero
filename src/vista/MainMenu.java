package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Menú Principal del Sistema Bancario BEB.
 * Punto de entrada de la aplicación.
 *
 * @author Dyron Torres
 */
public class MainMenu extends JFrame {

    private static final Color COLOR_PRIMARIO   = new Color(26,  82, 118);
    private static final Color COLOR_SECUNDARIO = new Color(41, 128, 185);
    private static final Color COLOR_FONDO      = new Color(245, 248, 250);
    private static final Color COLOR_BLANCO     = Color.WHITE;

    public MainMenu() {
        setTitle("BEB – Sistema Bancario Entidad Bancaria");
        setSize(740, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        initComponents();
    }

    private void initComponents() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(COLOR_FONDO);

        // ---- CABECERA ----
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(COLOR_PRIMARIO);
        header.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel titulo    = new JLabel("BANCO ENTIDAD BANCARIA");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(COLOR_BLANCO);

        JLabel subtitulo = new JLabel("Sistema de Gestión – Seleccione un módulo");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(189, 215, 238));

        header.add(titulo,    BorderLayout.CENTER);
        header.add(subtitulo, BorderLayout.SOUTH);
        root.add(header, BorderLayout.NORTH);

        // ---- GRID DE MÓDULOS ----
        JPanel grid = new JPanel(new GridLayout(2, 4, 16, 16));
        grid.setBackground(COLOR_FONDO);
        grid.setBorder(BorderFactory.createEmptyBorder(28, 28, 12, 28));

        grid.add(crearModulo("Clientes",          new Color(52, 152, 219),  () -> new FormCliente().setVisible(true)));
        grid.add(crearModulo("Cuentas de Ahorro", new Color(39, 174,  96),  () -> new FormCuentaAhorro().setVisible(true)));
        grid.add(crearModulo("Transacciones",     new Color(155, 89, 182),  () -> new FormTransaccion().setVisible(true)));
        grid.add(crearModulo("Productos Fin.",    new Color(230, 126,  34),  () -> new FormProducto().setVisible(true)));
        grid.add(crearModulo("Asesores",          new Color(41,  128, 185),  () -> new FormAsesor().setVisible(true)));
        grid.add(crearModulo("Contratos",         new Color(192,  57,  43),  () -> new FormContrato().setVisible(true)));
        grid.add(crearModulo("Planes de Inv.",    new Color(26,  188, 156),  () -> new FormPlanInversion().setVisible(true)));
        grid.add(crearModulo("Reporte General",   COLOR_PRIMARIO,            () -> new FormReporteGeneral().setVisible(true)));

        root.add(grid, BorderLayout.CENTER);

        // ---- PIE ----
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 8));
        footer.setBackground(new Color(236, 240, 241));
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(189, 195, 199)));

        JLabel lblVersion = new JLabel("Dyron Torres");
        lblVersion.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblVersion.setForeground(new Color(127, 140, 141));

        JButton btnSalir = new JButton("Salir");
        btnSalir.setBackground(new Color(192, 57, 43));
        btnSalir.setForeground(COLOR_BLANCO);
        btnSalir.setFocusPainted(false);
        btnSalir.setBorderPainted(false);
        btnSalir.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSalir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSalir.addActionListener(e -> System.exit(0));

        footer.add(lblVersion);
        footer.add(btnSalir);
        root.add(footer, BorderLayout.SOUTH);

        add(root);
    }

    /**
     * Crea una tarjeta-botón para cada módulo.
     * @param icono    emoji o símbolo visual
     * @param nombre   nombre del módulo
     * @param color    color de fondo
     * @param accion   lambda que abre el formulario
     */
    private JPanel crearModulo(String nombre, Color color, Runnable accion) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(COLOR_BLANCO);
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 230, 240), 1),
            BorderFactory.createEmptyBorder(16, 12, 16, 12)
        ));

        // Barra superior de color
        JPanel barra = new JPanel();
        barra.setBackground(color);
        barra.setPreferredSize(new Dimension(0, 5));
        card.add(barra, BorderLayout.NORTH);

        JLabel lblNombre = new JLabel(nombre, JLabel.CENTER);
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblNombre.setForeground(new Color(44, 62, 80));
        card.add(lblNombre, BorderLayout.CENTER);

        // Efecto hover
        card.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                card.setBackground(new Color(235, 245, 255));
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(color, 2),
                    BorderFactory.createEmptyBorder(15, 11, 15, 11)
                ));
            }
            @Override public void mouseExited(MouseEvent e) {
                card.setBackground(COLOR_BLANCO);
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(220, 230, 240), 1),
                    BorderFactory.createEmptyBorder(16, 12, 16, 12)
                ));
            }
            @Override public void mouseClicked(MouseEvent e) { accion.run(); }
        });

        return card;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) {}
            new MainMenu().setVisible(true);
        });
    }
}
