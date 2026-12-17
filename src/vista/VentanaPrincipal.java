/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author pazga
 */

import controlador.TorneoControlador;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import modelo.Equipo;
import modelo.Torneo;

public class VentanaPrincipal extends JFrame implements IVistaTorneo {

    // Paleta 60-30-10
    private static final Color COLOR_FONDO_60 = new Color(248, 250, 252);   // #F8FAFC
    private static final Color COLOR_SIDEBAR_30 = new Color(30, 41, 59);    // #1E293B
    private static final Color COLOR_ACENTO_10 = new Color(37, 99, 235);    // #2563EB
    private static final Color COLOR_TEXTO_OSCURO = new Color(15, 23, 42);  // #0F172A
    private static final Color COLOR_BORDE = new Color(203, 213, 225);      // #CBD5E1
    private static final Color COLOR_PELIGRO = new Color(220, 38, 38);      // #DC2626

    private TorneoControlador controlador;

    // Navegación
    private CardLayout cardLayout;
    private JPanel panelCentralCards;
    private JButton btnNavInscriptos;
    private JButton btnNavAlta;
    private JButton btnNavFichas;
    private JButton btnNavReportes;
    private JLabel lblEstadoSidebar;

    // CARD 1: Equipos Inscriptos
    private JLabel lblBannerSimulacion;
    private JTextField txtBuscar;
    private JComboBox<String> cmbFiltroJuego;
    private JTable tablaInscriptos;
    private DefaultTableModel modeloTabla;
    private JLabel lblEstadoVacioTabla;

    // CARD 2: Nueva Inscripción de Equipo
    private JTextField txtIdPreview;
    private JTextField txtNombreEquipo;
    private JComboBox<String> cmbJuegoAlta;
    private JTextField txtCapitan;
    private JTextField txtIntegrantes;
    private JTextField txtPuntajeBase;
    private JRadioButton rbTitular;
    private JRadioButton rbAcademia;
    private JRadioButton rbExhibicion;
    private JLabel lblDatoEspecifico;
    private JTextField txtDatoEspecifico;
    private JCheckBox chkReglamento;

    // CARD 3: Fichas por Juego
    private JComboBox<String> cmbJuegoFichas;
    private JLabel lblLogoJuego;
    private JLabel lblCuposJuego;
    private JList<Equipo> listaEquiposJuego;
    private DefaultListModel<Equipo> modeloListaJuego;
    private JLabel lblFichaNombre;
    private JLabel lblFichaIdTipo;
    private JLabel lblFichaEstado;
    private JLabel lblFichaDetalle;
    private JLabel lblFichaCuota;
    private JLabel lblFichaRanking;
    private JLabel lblFichaPlayoffs;

    // CARD 4: Reportes
    private JComboBox<String> cmbTipoReporte;
    private JLabel lblKpiInscriptos;
    private JLabel lblKpiRecaudacion;
    private JLabel lblKpiClasificados;
    private GraficoBarrasPanel panelGrafico;

    public VentanaPrincipal() {
        configurarVentana();
        inicializarMenuBar();
        inicializarLayoutPrincipal();
    }

    public void setControlador(TorneoControlador controlador) {
        this.controlador = controlador;
    }

    private void configurarVentana() {
        setTitle("Simulación Esports - Final Interfaz Gráfica - Gastón Paz");
        setSize(1200, 740);
        setMinimumSize(new Dimension(1040, 660));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    private void inicializarMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemGuardar = new JMenuItem("Guardar cambios ahora");
        itemGuardar.addActionListener(e -> controlador.guardarManual());

        JMenuItem itemRecargar = new JMenuItem("Recargar desde archivo .txt");
        itemRecargar.addActionListener(e -> controlador.inicializarDatos());

        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.addActionListener(e -> System.exit(0));

        menuArchivo.add(itemGuardar);
        menuArchivo.add(itemRecargar);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);

        JMenu menuTorneo = new JMenu("Torneo");
        JMenuItem itemSimular = new JMenuItem("Simular torneo");
        itemSimular.addActionListener(e -> controlador.simularFechaTorneo());
        menuTorneo.add(itemSimular);

        JMenu menuAyuda = new JMenu("Ayuda");
        JMenuItem itemAcerca = new JMenuItem("Reglamento del Torneo");
        itemAcerca.addActionListener(e -> mostrarExito(
                "Administrador de Torneos de Esports (MVC + DAO)\n"
                + "• Cupo máximo: 8 equipos por juego.\n"
                + "• Mínimo para simular fecha: 3 equipos clasificables en el mismo juego (+100 pts al ganador).\n"
                + "• Umbral Playoffs: 200 puntos de ranking.\n"
                + "• Un mismo club puede inscribirse en distintos juegos, pero solo una vez por juego."
        ));
        menuAyuda.add(itemAcerca);

        menuBar.add(menuArchivo);
        menuBar.add(menuTorneo);
        menuBar.add(menuAyuda);
        setJMenuBar(menuBar);
    }

    private void inicializarLayoutPrincipal() {
        add(crearSidebar(), BorderLayout.WEST);

        cardLayout = new CardLayout();
        panelCentralCards = new JPanel(cardLayout);
        panelCentralCards.setBackground(COLOR_FONDO_60);

        panelCentralCards.add(crearCardInscriptos(), "CARD_INSCRIPTOS");
        panelCentralCards.add(crearCardAlta(), "CARD_ALTA");
        panelCentralCards.add(crearCardFichas(), "CARD_FICHAS");
        panelCentralCards.add(crearCardReportes(), "CARD_REPORTES");

        add(panelCentralCards, BorderLayout.CENTER);
        marcarBotonActivo(btnNavInscriptos);
    }

    private JPanel crearSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, 700));
        sidebar.setBackground(COLOR_SIDEBAR_30);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(24, 16, 24, 16));

        JLabel lblTituloApp = new JLabel("ESPORTS MANAGER");
        lblTituloApp.setForeground(Color.WHITE);
        lblTituloApp.setFont(new Font("SansSerif", Font.BOLD, 19));
        lblTituloApp.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblSubtitulo = new JLabel("Liga Oficial por Equipos 2026");
        lblSubtitulo.setForeground(new Color(148, 163, 184));
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblSubtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(lblTituloApp);
        sidebar.add(Box.createVerticalStrut(4));
        sidebar.add(lblSubtitulo);
        sidebar.add(Box.createVerticalStrut(32));

        btnNavInscriptos = crearBotonSidebar("Equipos Inscriptos", "CARD_INSCRIPTOS");
        btnNavAlta = crearBotonSidebar("Inscribir Equipo", "CARD_ALTA");
        btnNavFichas = crearBotonSidebar("Fichas por Juego", "CARD_FICHAS");
        btnNavReportes = crearBotonSidebar("Reportes y Gráficos", "CARD_REPORTES");

        sidebar.add(btnNavInscriptos);
        sidebar.add(Box.createVerticalStrut(12));
        sidebar.add(btnNavAlta);
        sidebar.add(Box.createVerticalStrut(12));
        sidebar.add(btnNavFichas);
        sidebar.add(Box.createVerticalStrut(12));
        sidebar.add(btnNavReportes);

        sidebar.add(Box.createVerticalGlue());

        lblEstadoSidebar = new JLabel("<html>Equipos: 0<br>Clasificados: 0</html>");
        lblEstadoSidebar.setForeground(new Color(203, 213, 225));
        lblEstadoSidebar.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblEstadoSidebar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85)),
                new EmptyBorder(12, 12, 12, 12)
        ));
        lblEstadoSidebar.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(lblEstadoSidebar);

        return sidebar;
    }

    private JButton crearBotonSidebar(String texto, String cardDestino) {
        JButton btn = new JButton(texto);
        btn.setMaximumSize(new Dimension(220, 48));
        btn.setPreferredSize(new Dimension(220, 48));
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(COLOR_SIDEBAR_30);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);

        btn.addActionListener(e -> navegarA(cardDestino));
        return btn;
    }

    private void marcarBotonActivo(JButton activo) {
        JButton[] todos = {btnNavInscriptos, btnNavAlta, btnNavFichas, btnNavReportes};
        for (JButton b : todos) {
            b.setBackground(b == activo ? COLOR_ACENTO_10 : COLOR_SIDEBAR_30);
        }
    }

    // =========================================================================
    // PANTALLA 1: GESTIÓN DE EQUIPOS INSCRIPTOS
    // =========================================================================
    private JPanel crearCardInscriptos() {
        JPanel panel = new JPanel(new BorderLayout(16, 16));
        panel.setBackground(COLOR_FONDO_60);
        panel.setBorder(new EmptyBorder(24, 24, 24, 24));

        JPanel panelTop = new JPanel(new BorderLayout(12, 12));
        panelTop.setBackground(COLOR_FONDO_60);

        JLabel lblTitulo = new JLabel("Gestión de Equipos Inscriptos");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitulo.setForeground(COLOR_TEXTO_OSCURO);
        panelTop.add(lblTitulo, BorderLayout.NORTH);

        JPanel barraFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        barraFiltros.setBackground(Color.WHITE);
        barraFiltros.setBorder(BorderFactory.createLineBorder(COLOR_BORDE));

        barraFiltros.add(new JLabel("Buscar (Equipo, ID o Capitán):"));
        txtBuscar = new JTextField(16);
        txtBuscar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                controlador.filtrarTabla(txtBuscar.getText(), (String) cmbFiltroJuego.getSelectedItem());
            }
        });
        barraFiltros.add(txtBuscar);

        barraFiltros.add(new JLabel("Juego:"));
        cmbFiltroJuego = new JComboBox<>();
        cmbFiltroJuego.addItem("Todos los juegos");
        for (String j : Torneo.JUEGOS_OFICIALES) {
            cmbFiltroJuego.addItem(j);
        }
        cmbFiltroJuego.addActionListener(e ->
                controlador.filtrarTabla(txtBuscar.getText(), (String) cmbFiltroJuego.getSelectedItem())
        );
        barraFiltros.add(cmbFiltroJuego);

        JButton btnIrAlta = crearBotonPrimario("+ Inscribir Equipo");
        btnIrAlta.addActionListener(e -> navegarA("CARD_ALTA"));
        barraFiltros.add(btnIrAlta);

        panelTop.add(barraFiltros, BorderLayout.CENTER);
        
        // Banner en vivo para la simulación automática (justo debajo de barraFiltros)
        lblBannerSimulacion = new JLabel("Simulando torneo...", SwingConstants.CENTER);
        lblBannerSimulacion.setOpaque(true);
        lblBannerSimulacion.setBackground(new Color(219, 234, 254)); // #DBEAFE
        lblBannerSimulacion.setForeground(new Color(30, 58, 138));   // #1E3A8A
        lblBannerSimulacion.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblBannerSimulacion.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(147, 197, 253)),
                new EmptyBorder(8, 12, 8, 12)
        ));
        lblBannerSimulacion.setVisible(false);
        panelTop.add(lblBannerSimulacion, BorderLayout.SOUTH);
        
        panel.add(panelTop, BorderLayout.NORTH);

        String[] columnas = {"ID", "Equipo", "Categoría", "Juego", "Capitán (Roster)", "Estado", "Cuota ($)", "Ranking"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaInscriptos = new JTable(modeloTabla);
        tablaInscriptos.setRowHeight(32);
        tablaInscriptos.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tablaInscriptos.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tablaInscriptos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollTabla = new JScrollPane(tablaInscriptos);
        scrollTabla.setBorder(BorderFactory.createLineBorder(COLOR_BORDE));

        lblEstadoVacioTabla = new JLabel("No hay equipos registrados que coincidan con el filtro.", SwingConstants.CENTER);
        lblEstadoVacioTabla.setFont(new Font("SansSerif", Font.ITALIC, 14));
        lblEstadoVacioTabla.setForeground(new Color(100, 116, 139));

        JPanel centroTabla = new JPanel(new BorderLayout());
        centroTabla.setBackground(Color.WHITE);
        centroTabla.add(scrollTabla, BorderLayout.CENTER);
        centroTabla.add(lblEstadoVacioTabla, BorderLayout.SOUTH);
        panel.add(centroTabla, BorderLayout.CENTER);

        JPanel barraAcciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 8));
        barraAcciones.setBackground(COLOR_FONDO_60);

        JButton btnSimular = crearBotonSecundario("Simular Torneo");
        btnSimular.addActionListener(e -> controlador.simularFechaTorneo());

        JButton btnSumarPuntos = crearBotonSecundario("Sumar Puntos Manual");
        btnSumarPuntos.addActionListener(e -> accionSumarPuntosDesdeTabla());

        JButton btnSancionar = crearBotonSecundario("Sancionar Equipo");
        btnSancionar.addActionListener(e -> controlador.sancionarEquipo(obtenerIdFilaSeleccionada()));

        JButton btnEliminar = new JButton("Eliminar Equipo");
        btnEliminar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnEliminar.setBackground(COLOR_PELIGRO);
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setPreferredSize(new Dimension(170, 40));
        btnEliminar.addActionListener(e -> controlador.eliminarEquipo(obtenerIdFilaSeleccionada()));

        barraAcciones.add(btnSimular);
        barraAcciones.add(btnSumarPuntos);
        barraAcciones.add(btnSancionar);
        barraAcciones.add(btnEliminar);
        panel.add(barraAcciones, BorderLayout.SOUTH);

        return panel;
    }

    private String obtenerIdFilaSeleccionada() {
        int fila = tablaInscriptos.getSelectedRow();
        if (fila == -1) {
            return "";
        }
        return modeloTabla.getValueAt(fila, 0).toString();
    }

    private void accionSumarPuntosDesdeTabla() {
        String id = obtenerIdFilaSeleccionada();
        if (id.isEmpty()) {
            mostrarError("Seleccione un equipo de la tabla antes de sumar puntos.");
            return;
        }
        String input = JOptionPane.showInputDialog(this, "Ingrese la cantidad de puntos oficiales a sumar:", "Sumar Puntos", JOptionPane.QUESTION_MESSAGE);
        if (input != null) {
            controlador.sumarPuntos(id, input);
        }
    }

    // =========================================================================
    // PANTALLA 2: INSCRIBIR EQUIPO (ID Autoincremental + JRadioButton + JCheckBox)
    // =========================================================================
    private JPanel crearCardAlta() {
        JPanel panel = new JPanel(new BorderLayout(16, 16));
        panel.setBackground(COLOR_FONDO_60);
        panel.setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel lblTitulo = new JLabel("Inscribir Nuevo Equipo");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitulo.setForeground(COLOR_TEXTO_OSCURO);
        panel.add(lblTitulo, BorderLayout.NORTH);

        JPanel formCard = new JPanel(new GridBagLayout());
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                new EmptyBorder(24, 32, 24, 32)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 10, 9, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Fila 0: ID Autogenerado (solo lectura) y Juego
        gbc.gridx = 0; gbc.gridy = 0;
        formCard.add(new JLabel("ID Asignado (Automático):"), gbc);
        gbc.gridx = 1;
        txtIdPreview = new JTextField("LOL-01", 16);
        txtIdPreview.setEditable(false);
        txtIdPreview.setBackground(new Color(241, 245, 249));
        txtIdPreview.setFont(new Font("SansSerif", Font.BOLD, 13));
        formCard.add(txtIdPreview, gbc);

        gbc.gridx = 2;
        formCard.add(new JLabel("Juego / Disciplina:"), gbc);
        gbc.gridx = 3;
        cmbJuegoAlta = new JComboBox<>(Torneo.JUEGOS_OFICIALES.toArray(new String[0]));
        cmbJuegoAlta.addActionListener(e -> {
            if (controlador != null) {
                txtIdPreview.setText(controlador.obtenerPreviewSiguienteId((String) cmbJuegoAlta.getSelectedItem()));
            }
        });
        formCard.add(cmbJuegoAlta, gbc);

        // Fila 1: Nombre del Equipo y Capitán
        gbc.gridx = 0; gbc.gridy = 1;
        formCard.add(new JLabel("Nombre del Equipo / Club:"), gbc);
        gbc.gridx = 1;
        txtNombreEquipo = new JTextField(16);
        formCard.add(txtNombreEquipo, gbc);

        gbc.gridx = 2;
        formCard.add(new JLabel("Nombre del Capitán:"), gbc);
        gbc.gridx = 3;
        txtCapitan = new JTextField(16);
        formCard.add(txtCapitan, gbc);

        // Fila 2: Cantidad de Integrantes y Puntaje Base
        gbc.gridx = 0; gbc.gridy = 2;
        formCard.add(new JLabel("Cantidad Integrantes (2 a 7):"), gbc);
        gbc.gridx = 1;
        txtIntegrantes = new JTextField("5", 16);
        formCard.add(txtIntegrantes, gbc);

        gbc.gridx = 2;
        formCard.add(new JLabel("Puntaje Base Inicial:"), gbc);
        gbc.gridx = 3;
        txtPuntajeBase = new JTextField("100", 16);
        formCard.add(txtPuntajeBase, gbc);

        // Fila 3: JRadioButton + ButtonGroup para Categoría de Equipo
        gbc.gridx = 0; gbc.gridy = 3;
        formCard.add(new JLabel("Categoría de Equipo:"), gbc);

        JPanel panelRadios = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        panelRadios.setBackground(Color.WHITE);
        rbTitular = new JRadioButton("Equipo Titular", true);
        rbAcademia = new JRadioButton("Equipo Academia (-30% beca)");
        rbExhibicion = new JRadioButton("Equipo Exhibición (Showmatch)");

        rbTitular.setBackground(Color.WHITE);
        rbAcademia.setBackground(Color.WHITE);
        rbExhibicion.setBackground(Color.WHITE);

        ButtonGroup grupoTipo = new ButtonGroup();
        grupoTipo.add(rbTitular);
        grupoTipo.add(rbAcademia);
        grupoTipo.add(rbExhibicion);

        rbTitular.addActionListener(e -> actualizarCampoEspecificoAlta());
        rbAcademia.addActionListener(e -> actualizarCampoEspecificoAlta());
        rbExhibicion.addActionListener(e -> actualizarCampoEspecificoAlta());

        panelRadios.add(rbTitular);
        panelRadios.add(rbAcademia);
        panelRadios.add(rbExhibicion);

        gbc.gridx = 1; gbc.gridwidth = 3;
        formCard.add(panelRadios, gbc);
        gbc.gridwidth = 1;

        // Fila 4: Atributo específico de la subclase elegida
        gbc.gridx = 0; gbc.gridy = 4;
        lblDatoEspecifico = new JLabel("Liga / División de Origen:");
        formCard.add(lblDatoEspecifico, gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        txtDatoEspecifico = new JTextField(24);
        formCard.add(txtDatoEspecifico, gbc);
        gbc.gridwidth = 1;

        // Fila 5: JCheckBox Reglamento
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 4;
        chkReglamento = new JCheckBox("Acepto el reglamento oficial del torneo y confirmo la titularidad del roster.");
        chkReglamento.setBackground(Color.WHITE);
        chkReglamento.setFont(new Font("SansSerif", Font.BOLD, 13));
        formCard.add(chkReglamento, gbc);

        // Fila 6: Botones
        JPanel panelBotonesAlta = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 12));
        panelBotonesAlta.setBackground(Color.WHITE);

        JButton btnLimpiar = crearBotonSecundario("Limpiar Campos");
        btnLimpiar.addActionListener(e -> limpiarFormularioAlta());

        JButton btnGuardar = crearBotonPrimario("Registrar Equipo");
        btnGuardar.addActionListener(e -> controlador.registrarEquipo(
                obtenerTipoSeleccionado(),
                txtNombreEquipo.getText(),
                (String) cmbJuegoAlta.getSelectedItem(),
                txtCapitan.getText(),
                txtIntegrantes.getText(),
                txtPuntajeBase.getText(),
                txtDatoEspecifico.getText(),
                chkReglamento.isSelected()
        ));

        panelBotonesAlta.add(btnLimpiar);
        panelBotonesAlta.add(btnGuardar);

        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 4;
        formCard.add(panelBotonesAlta, gbc);

        panel.add(formCard, BorderLayout.CENTER);
        return panel;
    }

    private void actualizarCampoEspecificoAlta() {
        if (rbTitular.isSelected()) {
            lblDatoEspecifico.setText("Liga / División de Origen (ej. LLA):");
            txtDatoEspecifico.setText("");
        } else if (rbAcademia.isSelected()) {
            lblDatoEspecifico.setText("Edad Promedio del Roster (14 a 21):");
            txtDatoEspecifico.setText("");
        } else {
            lblDatoEspecifico.setText("Sponsor / Evento de Invitación:");
            txtDatoEspecifico.setText("");
        }
    }

    private String obtenerTipoSeleccionado() {
        if (rbAcademia.isSelected()) return "ACADEMIA";
        if (rbExhibicion.isSelected()) return "EXHIBICION";
        return "TITULAR";
    }

    // =========================================================================
    // PANTALLA 3: FICHAS POR JUEGO (JList + ImageIcon SCALE_SMOOTH)
    // =========================================================================
    private JPanel crearCardFichas() {
        JPanel panel = new JPanel(new BorderLayout(16, 16));
        panel.setBackground(COLOR_FONDO_60);
        panel.setBorder(new EmptyBorder(24, 24, 24, 24));

        JLabel lblTitulo = new JLabel("Fichas Técnicas por Juego");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitulo.setForeground(COLOR_TEXTO_OSCURO);
        panel.add(lblTitulo, BorderLayout.NORTH);

        JPanel contenidoDividido = new JPanel(new GridLayout(1, 2, 20, 0));
        contenidoDividido.setBackground(COLOR_FONDO_60);

        JPanel panelIzq = new JPanel(new BorderLayout(12, 12));
        panelIzq.setBackground(Color.WHITE);
        panelIzq.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                new EmptyBorder(16, 16, 16, 16)
        ));

        JPanel headerJuego = new JPanel(new BorderLayout(12, 8));
        headerJuego.setBackground(Color.WHITE);

        cmbJuegoFichas = new JComboBox<>(Torneo.JUEGOS_OFICIALES.toArray(new String[0]));
        cmbJuegoFichas.addActionListener(e ->
                controlador.cargarListaPorJuego((String) cmbJuegoFichas.getSelectedItem())
        );

        lblLogoJuego = new JLabel("", SwingConstants.CENTER);
        lblLogoJuego.setPreferredSize(new Dimension(110, 110));
        lblLogoJuego.setBorder(BorderFactory.createLineBorder(COLOR_BORDE));

        lblCuposJuego = new JLabel("Cupos ocupados: 0 / 8", SwingConstants.CENTER);
        lblCuposJuego.setFont(new Font("SansSerif", Font.BOLD, 13));

        headerJuego.add(cmbJuegoFichas, BorderLayout.NORTH);
        headerJuego.add(lblLogoJuego, BorderLayout.CENTER);
        headerJuego.add(lblCuposJuego, BorderLayout.SOUTH);

        modeloListaJuego = new DefaultListModel<>();
        listaEquiposJuego = new JList<>(modeloListaJuego);
        listaEquiposJuego.setFont(new Font("SansSerif", Font.PLAIN, 14));
        listaEquiposJuego.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        listaEquiposJuego.addListSelectionListener(evt -> {
            if (!evt.getValueIsAdjusting()) {
                controlador.seleccionarFichaEquipo(listaEquiposJuego.getSelectedValue());
            }
        });

        panelIzq.add(headerJuego, BorderLayout.NORTH);
        panelIzq.add(new JScrollPane(listaEquiposJuego), BorderLayout.CENTER);

        JPanel panelDer = new JPanel();
        panelDer.setBackground(Color.WHITE);
        panelDer.setLayout(new BoxLayout(panelDer, BoxLayout.Y_AXIS));
        panelDer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                new EmptyBorder(24, 24, 24, 24)
        ));

        lblFichaNombre = new JLabel("Seleccione un equipo de la lista");
        lblFichaNombre.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblFichaNombre.setForeground(COLOR_ACENTO_10);

        lblFichaIdTipo = new JLabel("ID: - | Categoría: -");
        lblFichaEstado = new JLabel("Estado: -");
        lblFichaDetalle = new JLabel("Detalle: -");
        lblFichaCuota = new JLabel("Cuota de inscripción: -");
        lblFichaRanking = new JLabel("Puntaje Ranking: -");
        lblFichaPlayoffs = new JLabel("Estado Clasificación: -");
        lblFichaPlayoffs.setFont(new Font("SansSerif", Font.BOLD, 14));

        panelDer.add(lblFichaNombre);
        panelDer.add(Box.createVerticalStrut(12));
        panelDer.add(lblFichaIdTipo);
        panelDer.add(Box.createVerticalStrut(10));
        panelDer.add(lblFichaEstado);
        panelDer.add(Box.createVerticalStrut(10));
        panelDer.add(lblFichaDetalle);
        panelDer.add(Box.createVerticalStrut(10));
        panelDer.add(lblFichaCuota);
        panelDer.add(Box.createVerticalStrut(10));
        panelDer.add(lblFichaRanking);
        panelDer.add(Box.createVerticalStrut(20));
        panelDer.add(lblFichaPlayoffs);

        contenidoDividido.add(panelIzq);
        contenidoDividido.add(panelDer);
        panel.add(contenidoDividido, BorderLayout.CENTER);

        return panel;
    }

    private void cargarLogoEscalado(String juego) {
        String archivo = "/imagenes/lol.png";
        if (juego.contains("Valorant")) archivo = "/imagenes/val.png";
        else if (juego.contains("Counter")) archivo = "/imagenes/cs2.png";
        else if (juego.contains("Rocket")) archivo = "/imagenes/rl.png";

        URL url = getClass().getResource(archivo);
        if (url != null) {
            ImageIcon iconoOriginal = new ImageIcon(url);
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(96, 96, Image.SCALE_SMOOTH);
            lblLogoJuego.setIcon(new ImageIcon(imagenEscalada));
            lblLogoJuego.setText("");
        } else {
            lblLogoJuego.setIcon(null);
            lblLogoJuego.setText(juego);
        }
    }

    // =========================================================================
    // PANTALLA 4: REPORTES Y ESTADÍSTICAS
    // =========================================================================
    private JPanel crearCardReportes() {
        JPanel panel = new JPanel(new BorderLayout(16, 16));
        panel.setBackground(COLOR_FONDO_60);
        panel.setBorder(new EmptyBorder(24, 24, 24, 24));

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(COLOR_FONDO_60);

        JLabel lblTitulo = new JLabel("Reportes y Estadísticas del Torneo");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        top.add(lblTitulo, BorderLayout.WEST);

        cmbTipoReporte = new JComboBox<>(new String[]{"Equipos por Juego", "Recaudación por Juego ($)"});
        cmbTipoReporte.addActionListener(e -> {
            String sel = cmbTipoReporte.getSelectedIndex() == 1 ? "RECAUDACION" : "INSCRIPTOS";
            controlador.actualizarReporte(sel);
        });
        top.add(cmbTipoReporte, BorderLayout.EAST);

        JPanel panelKpis = new JPanel(new GridLayout(1, 3, 16, 0));
        panelKpis.setBackground(COLOR_FONDO_60);
        panelKpis.setBorder(new EmptyBorder(12, 0, 12, 0));

        lblKpiInscriptos = crearTarjetaKpi("Total Equipos: 0");
        lblKpiRecaudacion = crearTarjetaKpi("Recaudación Total: $0");
        lblKpiClasificados = crearTarjetaKpi("Clasificados Playoffs: 0");

        panelKpis.add(lblKpiInscriptos);
        panelKpis.add(lblKpiRecaudacion);
        panelKpis.add(lblKpiClasificados);

        JPanel contenedorNorte = new JPanel(new BorderLayout());
        contenedorNorte.setBackground(COLOR_FONDO_60);
        contenedorNorte.add(top, BorderLayout.NORTH);
        contenedorNorte.add(panelKpis, BorderLayout.CENTER);

        panel.add(contenedorNorte, BorderLayout.NORTH);

        panelGrafico = new GraficoBarrasPanel();
        panelGrafico.setBorder(BorderFactory.createLineBorder(COLOR_BORDE));
        panel.add(panelGrafico, BorderLayout.CENTER);

        return panel;
    }

    private JLabel crearTarjetaKpi(String texto) {
        JLabel lbl = new JLabel(texto, SwingConstants.CENTER);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 15));
        lbl.setOpaque(true);
        lbl.setBackground(Color.WHITE);
        lbl.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE),
                new EmptyBorder(16, 12, 16, 12)
        ));
        return lbl;
    }

    private JButton crearBotonPrimario(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(COLOR_ACENTO_10);
        btn.setForeground(Color.WHITE);
        btn.setPreferredSize(new Dimension(180, 40));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JButton crearBotonSecundario(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(Color.WHITE);
        btn.setForeground(COLOR_TEXTO_OSCURO);
        btn.setPreferredSize(new Dimension(185, 40));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // =========================================================================
    // IMPLEMENTACIÓN IVistaTorneo
    // =========================================================================
    @Override
    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Atención", JOptionPane.ERROR_MESSAGE);
    }

    @Override
    public void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    @Override
    public boolean pedirConfirmacion(String mensaje) {
        int opcion = JOptionPane.showConfirmDialog(this, mensaje, "Confirmar Acción", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        return opcion == JOptionPane.YES_OPTION;
    }

    @Override
    public void navegarA(String nombreCard) {
        cardLayout.show(panelCentralCards, nombreCard);
        switch (nombreCard) {
            case "CARD_INSCRIPTOS": marcarBotonActivo(btnNavInscriptos); break;
            case "CARD_ALTA":
                marcarBotonActivo(btnNavAlta);
                limpiarFormularioAlta();
                break;
            case "CARD_FICHAS": marcarBotonActivo(btnNavFichas); break;
            case "CARD_REPORTES": marcarBotonActivo(btnNavReportes); break;
        }
    }

    @Override
    public void limpiarFormularioAlta() {
        txtNombreEquipo.setText("");
        txtCapitan.setText("");
        txtIntegrantes.setText("5");
        txtPuntajeBase.setText("100");
        txtDatoEspecifico.setText("");
        chkReglamento.setSelected(false);
        rbTitular.setSelected(true);
        actualizarCampoEspecificoAlta();
        if (controlador != null) {
            txtIdPreview.setText(controlador.obtenerPreviewSiguienteId((String) cmbJuegoAlta.getSelectedItem()));
        }
    }

    @Override
    public void actualizarTablaInscriptos(List<Object[]> filas) {
        modeloTabla.setRowCount(0);
        for (Object[] fila : filas) {
            modeloTabla.addRow(fila);
        }
        lblEstadoVacioTabla.setVisible(filas.isEmpty());
    }

    @Override
    public void actualizarListaFichasJuego(String juego, List<Equipo> equipos, int cuposUsados) {
        cargarLogoEscalado(juego);
        lblCuposJuego.setText("Cupos ocupados: " + cuposUsados + " / 8");
        modeloListaJuego.clear();
        for (Equipo eq : equipos) {
            modeloListaJuego.addElement(eq);
        }
        limpiarDetalleFicha();
    }
    
    @Override
    public void mostrarBannerSimulacion(String mensaje) {
        if (mensaje == null || mensaje.isEmpty()) {
            lblBannerSimulacion.setVisible(false);
        } else {
            lblBannerSimulacion.setText(mensaje);
            lblBannerSimulacion.setVisible(true);
        }
    }
    
    @Override
    public void mostrarDetalleFicha(String nombreEquipo, String id, String tipo, String juego,
                                    String estado, String detalleEspecifico, String cuota,
                                    int puntajeRanking, String estadoPlayoffs) {
        lblFichaNombre.setText(nombreEquipo);
        lblFichaIdTipo.setText("ID: " + id + "  |  Categoría: " + tipo + " (" + juego + ")");
        lblFichaEstado.setText("Estado de Inscripción: " + estado);
        lblFichaDetalle.setText("Información Específica: " + detalleEspecifico);
        lblFichaCuota.setText("Cuota Calculada: " + cuota);
        lblFichaRanking.setText("Puntaje Actual de Ranking: " + puntajeRanking + " pts");
        lblFichaPlayoffs.setText(estadoPlayoffs);
    }

    @Override
    public void limpiarDetalleFicha() {
        lblFichaNombre.setText("Seleccione un equipo de la lista");
        lblFichaIdTipo.setText("ID: - | Categoría: -");
        lblFichaEstado.setText("Estado: -");
        lblFichaDetalle.setText("Detalle: -");
        lblFichaCuota.setText("Cuota: -");
        lblFichaRanking.setText("Ranking: -");
        lblFichaPlayoffs.setText("-");
    }

    @Override
    public void actualizarGraficoYResumen(LinkedHashMap<String, Integer> datos, String titulo,
                                          String prefijoValor, int totalInscriptos,
                                          int recaudacionTotal, int totalClasificados) {
        lblKpiInscriptos.setText("Total Equipos: " + totalInscriptos);
        lblKpiRecaudacion.setText("Recaudación Total: $" + recaudacionTotal);
        lblKpiClasificados.setText("Clasificados Playoffs: " + totalClasificados);
        panelGrafico.actualizarDatos(datos, titulo, prefijoValor);
    }

    @Override
    public void actualizarEstadoSidebar(int totalInscriptos, int clasificados, int umbralPlayoffs) {
        lblEstadoSidebar.setText("<html>Equipos: " + totalInscriptos
                + "<br>Clasificados: " + clasificados
                + "<br>Umbral Playoffs: " + umbralPlayoffs + " pts</html>");
    }
}
