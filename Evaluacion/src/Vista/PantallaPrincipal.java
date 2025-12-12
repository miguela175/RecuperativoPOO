package Vista;

import Controlador.ControladorJuego;
import Modelo.Personaje;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PantallaPrincipal extends JFrame {
    private ControladorJuego controlador;


    private JTextField txtNombre;
    private JComboBox<String> comboTipo;
    private JSpinner spinnerNivel, spinnerHP, spinnerMP;


    private JList<String> listaPersonajes;
    private DefaultListModel<String> modeloLista;


    private JTextArea txtStats;


    private JTextArea txtAcciones;

    public PantallaPrincipal(ControladorJuego controlador) {
        this.controlador = controlador;
        configurarVentana();
        initComponents();
    }

    private void configurarVentana() {
        setTitle("Juego de Personajes");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(2, 2, 10, 10));
    }

    private void initComponents() {

        JPanel panelCreacion = crearPanelSeccion("CREAR PERSONAJE");
        panelCreacion.setLayout(new GridLayout(6, 2, 5, 5));

        panelCreacion.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelCreacion.add(txtNombre);

        panelCreacion.add(new JLabel("Clase:"));
        String[] tipos = {"Mago", "Arquero", "Caballero"};
        comboTipo = new JComboBox<>(tipos);
        panelCreacion.add(comboTipo);

        panelCreacion.add(new JLabel("Nivel:"));
        spinnerNivel = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        panelCreacion.add(spinnerNivel);

        panelCreacion.add(new JLabel("HP base:"));
        spinnerHP = new JSpinner(new SpinnerNumberModel(100, 1, 500, 10));
        panelCreacion.add(spinnerHP);

        panelCreacion.add(new JLabel("MP base:"));
        spinnerMP = new JSpinner(new SpinnerNumberModel(50, 0, 500, 10));
        panelCreacion.add(spinnerMP);

        JButton btnCrear = crearBotonAzul("Crear Personaje");
        btnCrear.addActionListener(this::crearPersonaje);
        panelCreacion.add(btnCrear);

        add(panelCreacion);


        JPanel panelPersonaje = crearPanelSeccion("PERSONAJE");
        panelPersonaje.setLayout(new BorderLayout());

        modeloLista = new DefaultListModel<>();
        listaPersonajes = new JList<>(modeloLista);
        listaPersonajes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaPersonajes.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && listaPersonajes.getSelectedIndex() != -1) {
                int index = listaPersonajes.getSelectedIndex();
                Personaje seleccionado = controlador.getInventario().get(index);
                controlador.seleccionarPersonaje(seleccionado);
                actualizarStats();
                actualizarAcciones();
            }
        });

        JScrollPane scrollLista = new JScrollPane(listaPersonajes);
        panelPersonaje.add(scrollLista, BorderLayout.CENTER);


        JPanel panelBotonesAccion = new JPanel(new GridLayout(4, 1, 5, 5));

        JButton btnAtacar = crearBotonAzul("ATACAR");
        btnAtacar.addActionListener(e -> ejecutarAccion("Atacar"));

        JButton btnMover = crearBotonAzul("MOVER");
        btnMover.addActionListener(e -> ejecutarAccion("Mover"));

        JButton btnDefender = crearBotonAzul("DEFENDER");
        btnDefender.addActionListener(e -> ejecutarAccion("Defender"));

        JButton btnHabilidad = crearBotonAzul("HABILIDAD ESPECIAL");
        btnHabilidad.addActionListener(e -> ejecutarAccion("Habilidad"));

        panelBotonesAccion.add(btnAtacar);
        panelBotonesAccion.add(btnMover);
        panelBotonesAccion.add(btnDefender);
        panelBotonesAccion.add(btnHabilidad);

        panelPersonaje.add(panelBotonesAccion, BorderLayout.SOUTH);
        add(panelPersonaje);


        JPanel panelStats = crearPanelSeccion("STATS");
        panelStats.setLayout(new BorderLayout());

        txtStats = new JTextArea();
        txtStats.setEditable(false);
        txtStats.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtStats.setText("Selecciona un personaje para ver sus stats...");

        JScrollPane scrollStats = new JScrollPane(txtStats);
        panelStats.add(scrollStats, BorderLayout.CENTER);
        add(panelStats);


        JPanel panelAcciones = crearPanelSeccion("ACCIONES");
        panelAcciones.setLayout(new BorderLayout());

        txtAcciones = new JTextArea();
        txtAcciones.setEditable(false);
        txtAcciones.setFont(new Font("Monospaced", Font.PLAIN, 11));
        txtAcciones.setText("=== REGISTRO DE ACCIONES ===\n\n");

        JScrollPane scrollAcciones = new JScrollPane(txtAcciones);
        panelAcciones.add(scrollAcciones, BorderLayout.CENTER);

        JButton btnLimpiar = crearBotonAzul("Limpiar Registro");
        btnLimpiar.addActionListener(e -> {
            controlador.limpiarRegistro();
            txtAcciones.setText("=== REGISTRO DE ACCIONES ===\n\n");
        });
        panelAcciones.add(btnLimpiar, BorderLayout.SOUTH);

        add(panelAcciones);
    }

    private JPanel crearPanelSeccion(String titulo) {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                titulo,
                0, 0,
                new Font("Arial", Font.BOLD, 12),
                Color.BLACK
        ));
        return panel;
    }

    private JButton crearBotonAzul(String texto) {
        JButton boton = new JButton(texto);
        boton.setBackground(new Color(0, 120, 215));
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 12));
        boton.setFocusPainted(false);
        return boton;
    }

    private void crearPersonaje(ActionEvent e) {
        String nombre = txtNombre.getText().trim();
        String tipo = (String) comboTipo.getSelectedItem();
        int nivel = (int) spinnerNivel.getValue();
        int hp = (int) spinnerHP.getValue();
        int mp = (int) spinnerMP.getValue();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa un nombre para el personaje");
            return;
        }

        controlador.crearPersonaje(nombre, tipo, nivel, hp, mp);


        actualizarListaPersonajes();


        txtNombre.setText("");
        spinnerNivel.setValue(1);
        spinnerHP.setValue(100);
        spinnerMP.setValue(50);

        actualizarAcciones();
    }

    private void actualizarListaPersonajes() {
        modeloLista.removeAllElements();
        for (Personaje p : controlador.getInventario()) {

            modeloLista.addElement(p.getNombre() + "(" + p.getTipo() + ")");
        }
    }

    private void ejecutarAccion(String accion) {
        if (listaPersonajes.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un personaje primero");
            return;
        }

        int index = listaPersonajes.getSelectedIndex();
        Personaje seleccionado = controlador.getInventario().get(index);
        controlador.seleccionarPersonaje(seleccionado);
        controlador.ejecutarAccion(accion);


        String mensaje = "";
        switch (accion) {
            case "Atacar":
                mensaje = seleccionado.getNombre() + " está atacando!";
                break;
            case "Mover":
                mensaje = seleccionado.getNombre() + " se está moviendo!";
                break;
            case "Defender":
                mensaje = seleccionado.getNombre() + " se está defendiendo!";
                break;
            case "Habilidad":
                mensaje = seleccionado.getNombre() + " usa: " + seleccionado.getHabilidadEspecial();
                break;
        }

        JOptionPane.showMessageDialog(this, mensaje);
        actualizarAcciones();
        actualizarStats();
    }

    private void actualizarStats() {
        Personaje p = controlador.getPersonajeSeleccionado();
        if (p == null) {
            txtStats.setText("Selecciona un personaje para ver sus stats...");
            return;
        }

        StringBuilder stats = new StringBuilder();
        stats.append("=== ").append(p.getNombre()).append(" ===\n");
        stats.append("Tipo: ").append(p.getTipo()).append("\n");
        stats.append("Nivel: ").append(p.getNivel()).append("\n");
        stats.append("Vida: ").append(p.getVida()).append("\n");
        stats.append("MP: ").append(p.getMp()).append("\n");
        stats.append("Velocidad: ").append(p.getVelocidad()).append("\n");
        stats.append("Defensa: ").append(p.getDefensa()).append("\n");
        stats.append(p.getNombreAtributoEspecial()).append(": ").append(p.getAtributoEspecial()).append("\n");
        stats.append("Habilidad Especial: ").append(p.getHabilidadEspecial()).append("\n");

        txtStats.setText(stats.toString());
    }

    private void actualizarAcciones() {
        txtAcciones.setText("=== REGISTRO DE ACCIONES ===\n\n");
        for (String accion : controlador.getRegistroAcciones()) {
            txtAcciones.append("• " + accion + "\n");
        }
        txtAcciones.setCaretPosition(txtAcciones.getDocument().getLength());
    }
}