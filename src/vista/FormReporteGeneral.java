package vista;

import dao.*;
import modelo.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/**
 * Reporte General del Sistema Bancario
 * Muestra resumen consolidado de: Clientes, Cuentas, Transacciones,
 * Contratos, Planes de Inversión, Productos y Asesores.
 *
 * @author Dyron Torres
 */
public class FormReporteGeneral extends JFrame {

    // DAOs
    private final ClienteDAO          clienteDAO          = new ClienteDAO();
    private final CuentaAhorroDAO     cuentaDAO           = new CuentaAhorroDAO();
    private final TransaccionDAO      transaccionDAO      = new TransaccionDAO();
    private final ContratoDAO         contratoDAO         = new ContratoDAO();
    private final PlanInversionDAO    planDAO             = new PlanInversionDAO();
    private final ProductoFinancieroDAO productoDAO       = new ProductoFinancieroDAO();
    private final AsesorFinancieroDAO asesorDAO           = new AsesorFinancieroDAO();

    // Colores corporativos
    private static final Color COLOR_PRIMARIO   = new Color(26, 82, 118);
    private static final Color COLOR_SECUNDARIO = new Color(41, 128, 185);
    private static final Color COLOR_ACENTO     = new Color(39, 174, 96);
    private static final Color COLOR_FONDO      = new Color(245, 248, 250);
    private static final Color COLOR_BLANCO     = Color.WHITE;
    private static final Color COLOR_TEXTO      = new Color(44, 62, 80);

    private JTabbedPane tabbedPane;

    public FormReporteGeneral() {
        setTitle("Reporte General – Sistema Bancario BEB");
        setSize(1100, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBackground(COLOR_FONDO);
        initComponents();
        cargarDatos();
    }

    // =========================================================
    //  CONSTRUCCIÓN DE LA INTERFAZ
    // =========================================================

    private void initComponents() {
        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setBackground(COLOR_FONDO);

        // ---- CABECERA ----
        contenedor.add(crearCabecera(), BorderLayout.NORTH);

        // ---- PESTAÑAS ----
        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabbedPane.setBackground(COLOR_FONDO);
        tabbedPane.setForeground(COLOR_PRIMARIO);
        contenedor.add(tabbedPane, BorderLayout.CENTER);

        // ---- BARRA INFERIOR ----
        contenedor.add(crearBarraInferior(), BorderLayout.SOUTH);

        add(contenedor);
    }

    /** Panel con título y subtítulo institucional */
    private JPanel crearCabecera() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_PRIMARIO);
        panel.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        JLabel titulo = new JLabel("REPORTE GENERAL DEL SISTEMA");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(COLOR_BLANCO);

        JLabel subtitulo = new JLabel("Banco Entidad Bancaria (BEB) – Resumen consolidado de todas las entidades");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitulo.setForeground(new Color(189, 215, 238));

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(subtitulo, BorderLayout.SOUTH);
        return panel;
    }

    /** Barra con botones de acción */
    private JPanel crearBarraInferior() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        panel.setBackground(new Color(236, 240, 241));
        panel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(189, 195, 199)));

        JButton btnActualizar = crearBoton("Actualizar", COLOR_SECUNDARIO);
        JButton btnCerrar     = crearBoton("Cerrar",     new Color(192, 57, 43));

        btnActualizar.addActionListener(e -> { tabbedPane.removeAll(); cargarDatos(); });
        btnCerrar.addActionListener(e -> dispose());

        panel.add(btnActualizar);
        panel.add(btnCerrar);
        return panel;
    }

    // =========================================================
    //  CARGA DE DATOS (una pestaña por entidad)
    // =========================================================

    private void cargarDatos() {
        cargarResumen();
        cargarTablaClientes();
        cargarTablaCuentas();
        cargarTablaTransacciones();
        cargarTablaContratos();
        cargarTablaPlanes();
        cargarTablaProductos();
        cargarTablaAsesores();
    }

    // --- 0. RESUMEN EJECUTIVO ---
    private void cargarResumen() {
        List<Cliente>           clientes     = clienteDAO.listarTodos();
        List<CuentaAhorro>      cuentas      = cuentaDAO.listarTodos();
        List<Transaccion>       transacciones= transaccionDAO.listarTodos();
        List<Contrato>          contratos    = contratoDAO.listarTodos();
        List<PlanInversion>     planes       = planDAO.listarTodos();
        List<ProductoFinanciero>productos    = productoDAO.listarTodos();
        List<AsesorFinanciero>  asesores     = asesorDAO.listarTodos();

        double totalSaldos  = cuentas.stream().mapToDouble(CuentaAhorro::getSaldo).sum();
        double totalMovim   = transacciones.stream().mapToDouble(Transaccion::getMonto).sum();
        long   cuentasActiv = cuentas.stream().filter(c -> "Activa".equalsIgnoreCase(c.getEstado())).count();
        long   contratosVig = contratos.stream().filter(c -> "Vigente".equalsIgnoreCase(c.getEstado())).count();
        long   planesActiv  = planes.stream().filter(p -> "Activo".equalsIgnoreCase(p.getEstado())).count();

        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("es", "PE"));

        // Panel de tarjetas
        JPanel panelTarjetas = new JPanel(new GridLayout(2, 4, 12, 12));
        panelTarjetas.setBackground(COLOR_FONDO);
        panelTarjetas.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        panelTarjetas.add(crearTarjeta("Clientes",           String.valueOf(clientes.size()),      new Color(52,  152, 219)));
        panelTarjetas.add(crearTarjeta("Cuentas Activas",    cuentasActiv + " / " + cuentas.size(),new Color(39,  174,  96)));
        panelTarjetas.add(crearTarjeta("Total Saldos",       nf.format(totalSaldos),               new Color(26,  188, 156)));
        panelTarjetas.add(crearTarjeta("Transacciones",      String.valueOf(transacciones.size()),  new Color(155,  89, 182)));
        panelTarjetas.add(crearTarjeta("Volumen Movido",     nf.format(totalMovim),                 new Color(230, 126,  34)));
        panelTarjetas.add(crearTarjeta("Contratos Vigentes", contratosVig + " / " + contratos.size(), new Color(231,  76,  60)));
        panelTarjetas.add(crearTarjeta("Planes Activos",     planesActiv + " / " + planes.size(),   new Color(52,  73,  94)));
        panelTarjetas.add(crearTarjeta("Asesores",           String.valueOf(asesores.size()),        new Color(41, 128, 185)));

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBackground(COLOR_FONDO);
        wrap.add(panelTarjetas, BorderLayout.NORTH);

        

        tabbedPane.addTab("Resumen", wrap);
    }

    /** Tarjeta de KPI */
    private JPanel crearTarjeta(String etiqueta, String valor, Color color) {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setBackground(COLOR_BLANCO);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 4, 0, 0, color),
            BorderFactory.createEmptyBorder(14, 14, 14, 14)
        ));

        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblValor.setForeground(color);

        JLabel lblEtiq = new JLabel(etiqueta.toUpperCase());
        lblEtiq.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lblEtiq.setForeground(new Color(127, 140, 141));

        card.add(lblValor, BorderLayout.CENTER);
        card.add(lblEtiq, BorderLayout.SOUTH);
        return card;
    }

    // --- 1. CLIENTES ---
    private void cargarTablaClientes() {
        String[] cols = {"ID", "Nombre", "Apellido", "DNI", "Dirección", "Teléfono", "Email", "F. Registro"};
        DefaultTableModel m = new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        for (Cliente c : clienteDAO.listarTodos())
            m.addRow(new Object[]{c.getIdCliente(), c.getNombre(), c.getApellido(), c.getDni(),
                c.getDireccion(), c.getTelefono(), c.getEmail(), c.getFechaRegistro()});
        tabbedPane.addTab("Clientes (" + m.getRowCount() + ")", crearScrollTabla(m));
    }

    // --- 2. CUENTAS DE AHORRO ---
    private void cargarTablaCuentas() {
        String[] cols = {"ID Cuenta", "N° Cuenta", "Saldo (S/)", "F. Apertura", "Estado", "ID Cliente"};
        DefaultTableModel m = new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        NumberFormat nf = NumberFormat.getNumberInstance(new Locale("es", "PE"));
        nf.setMinimumFractionDigits(2);
        for (CuentaAhorro ca : cuentaDAO.listarTodos())
            m.addRow(new Object[]{ca.getIdCuenta(), ca.getNumeroCuenta(), nf.format(ca.getSaldo()),
                ca.getFechaApertura(), ca.getEstado(), ca.getIdCliente()});
        tabbedPane.addTab("Cuentas (" + m.getRowCount() + ")", crearScrollTabla(m));
    }

    // --- 3. TRANSACCIONES ---
    private void cargarTablaTransacciones() {
        String[] cols = {"ID", "Tipo", "Monto (S/)", "Fecha", "Descripción", "ID Cuenta"};
        DefaultTableModel m = new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        NumberFormat nf = NumberFormat.getNumberInstance(new Locale("es", "PE"));
        nf.setMinimumFractionDigits(2);
        for (Transaccion t : transaccionDAO.listarTodos())
            m.addRow(new Object[]{t.getIdTransaccion(), t.getTipo(), nf.format(t.getMonto()),
                t.getFecha(), t.getDescripcion(), t.getIdCuenta()});
        tabbedPane.addTab("Transacciones (" + m.getRowCount() + ")", crearScrollTabla(m));
    }

    // --- 4. CONTRATOS ---
    private void cargarTablaContratos() {
        String[] cols = {"ID Contrato", "F. Inicio", "F. Fin", "Estado", "ID Cliente", "ID Producto"};
        DefaultTableModel m = new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        for (Contrato c : contratoDAO.listarTodos())
            m.addRow(new Object[]{c.getIdContrato(), c.getFechaInicio(), c.getFechaFin(),
                c.getEstado(), c.getIdCliente(), c.getIdProducto()});
        tabbedPane.addTab("Contratos (" + m.getRowCount() + ")", crearScrollTabla(m));
    }

    // --- 5. PLANES DE INVERSIÓN ---
    private void cargarTablaPlanes() {
        String[] cols = {"ID Plan", "Nombre Plan", "Tasa (%)", "Plazo (meses)", "Monto Mínimo (S/)", "Estado", "ID Cliente"};
        DefaultTableModel m = new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        NumberFormat nf = NumberFormat.getNumberInstance(new Locale("es", "PE"));
        nf.setMinimumFractionDigits(2);
        for (PlanInversion p : planDAO.listarTodos())
            m.addRow(new Object[]{p.getIdPlan(), p.getNombrePlan(), p.getTasaInteres(),
                p.getPlazoMeses(), nf.format(p.getMontoMinimo()), p.getEstado(), p.getIdCliente()});
        tabbedPane.addTab("Planes Inv. (" + m.getRowCount() + ")", crearScrollTabla(m));
    }

    // --- 6. PRODUCTOS FINANCIEROS ---
    private void cargarTablaProductos() {
        String[] cols = {"ID", "Nombre", "Tipo", "Descripción", "Tasa (%)", "Requisitos"};
        DefaultTableModel m = new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        for (ProductoFinanciero p : productoDAO.listarTodos())
            m.addRow(new Object[]{p.getIdProducto(), p.getNombre(), p.getTipo(),
                p.getDescripcion(), p.getTasaInteres(), p.getRequisitos()});
        tabbedPane.addTab("Productos (" + m.getRowCount() + ")", crearScrollTabla(m));
    }

    // --- 7. ASESORES FINANCIEROS ---
    private void cargarTablaAsesores() {
        String[] cols = {"ID", "Nombre", "Apellido", "Especialidad", "Email", "Teléfono"};
        DefaultTableModel m = new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r, int c) { return false; } };
        for (AsesorFinanciero a : asesorDAO.listarTodos())
            m.addRow(new Object[]{a.getIdAsesor(), a.getNombre(), a.getApellido(),
                a.getEspecialidad(), a.getEmail(), a.getTelefono()});
        tabbedPane.addTab("Asesores (" + m.getRowCount() + ")", crearScrollTabla(m));
    }

    // =========================================================
    //  HELPERS DE UI
    // =========================================================

    /** Envuelve un DefaultTableModel en un JScrollPane con estilo consistente */
    private JScrollPane crearScrollTabla(DefaultTableModel modelo) {
        JTable tabla = new JTable(modelo);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabla.setRowHeight(24);
        tabla.setGridColor(new Color(220, 225, 229));
        tabla.setSelectionBackground(new Color(174, 214, 241));
        tabla.setSelectionForeground(COLOR_TEXTO);
        tabla.setShowVerticalLines(false);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabla.getTableHeader().setBackground(COLOR_PRIMARIO);
        tabla.getTableHeader().setForeground(COLOR_BLANCO);
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 30));

        // Alternar colores de fila
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                if (!sel) setBackground(row % 2 == 0 ? COLOR_BLANCO : new Color(240, 248, 255));
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return this;
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        scroll.setBackground(COLOR_FONDO);
        return scroll;
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(COLOR_BLANCO);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(140, 34));
        return btn;
    }

    // =========================================================
    //  MAIN para prueba independiente xdxd
    // =========================================================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) {}
            new FormReporteGeneral().setVisible(true);
        });
    }
}
