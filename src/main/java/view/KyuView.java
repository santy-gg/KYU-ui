package view;

import model.KYU;
import model.Recurso;
import model.Turno;
import model.Observer;
import controller.KyuController;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class KyuView extends JFrame implements Observer {

    private final KYU kyu;
    private final KyuController controlador;

    // Componentes gráficos
    private DefaultListModel<String> modeloListaTurnos;
    private JList<String> listaTurnos;
    private JTextField campoNuevoTurno;
    private JButton botonAgregarTurno;
    private JButton botonDespachar;
    private JPanel panelRecursos;

    public KyuView(KYU kyu, KyuController controlador) {
        this.kyu = kyu;
        this.controlador = controlador;
        this.kyu.attach(this);
        this.kyu.getCoordinador().attach(this);

        armarVentana();
        configurarEventos();
    }

    private void armarVentana() {
        setTitle("KYU - Sistema de Fila Virtual");
        setSize(750, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. Panel de Fila Virtual
        JPanel panelFila = new JPanel(new BorderLayout(5, 5));
        panelFila.setBorder(new TitledBorder("Fila Virtual (Turnos en Espera)"));
        panelFila.setPreferredSize(new Dimension(300, 400));

        modeloListaTurnos = new DefaultListModel<>();
        listaTurnos = new JList<>(modeloListaTurnos);
        panelFila.add(new JScrollPane(listaTurnos), BorderLayout.CENTER);

        JPanel panelCrearTurno = new JPanel(new BorderLayout(5, 5));
        campoNuevoTurno = new JTextField();
        botonAgregarTurno = new JButton("Agregar Turno");
        panelCrearTurno.add(campoNuevoTurno, BorderLayout.CENTER);
        panelCrearTurno.add(botonAgregarTurno, BorderLayout.EAST);
        panelFila.add(panelCrearTurno, BorderLayout.SOUTH);

        // 2. Panel de Recursos
        JPanel panelDerecho = new JPanel(new BorderLayout(5, 5));
        panelDerecho.setBorder(new TitledBorder("Recursos de Atención"));

        panelRecursos = new JPanel();
        panelRecursos.setLayout(new BoxLayout(panelRecursos, BoxLayout.Y_AXIS));
        panelDerecho.add(new JScrollPane(panelRecursos), BorderLayout.CENTER);

        // 3. Panel de Acciones (Despacho)
        JPanel panelAcciones = new JPanel(new FlowLayout(FlowLayout.CENTER));
        botonDespachar = new JButton("Despachar Turno");
        botonDespachar.setFont(new Font("Arial", Font.BOLD, 14));
        panelAcciones.add(botonDespachar);

        add(panelFila, BorderLayout.WEST);
        add(panelDerecho, BorderLayout.CENTER);
        add(panelAcciones, BorderLayout.SOUTH);
    }

    private void configurarEventos() {
        botonDespachar.addActionListener(e -> controlador.despachar());

        botonAgregarTurno.addActionListener(e -> {
            String texto = campoNuevoTurno.getText().trim();
            if (texto.isEmpty()) {
                texto = "T" + controlador.getSiguienteNumeroTurno();
            }
            controlador.agregarTurno(texto);
            campoNuevoTurno.setText("");
        });
    }

    public void setDespachoHabilitado(boolean habilitado) {
        botonDespachar.setEnabled(habilitado);
    }

    public void display() {
        SwingUtilities.invokeLater(() -> {
            setVisible(true);
            update();
        });
    }

    @Override
    public void update() {
        SwingUtilities.invokeLater(() -> {
            // Consulta de turnos al modelo (getData)
            List<Turno> turnos = kyu.getTurnosEnEspera();
            modeloListaTurnos.clear();
            for (Turno turno : turnos) {
                modeloListaTurnos.addElement("Turno: " + turno.getId());
            }

            // Consulta de recursos y asignaciones (getData)
            List<Recurso> recursos = kyu.getCoordinador().getRecursos();
            Map<Recurso, Turno> asignaciones = kyu.getCoordinador().getAsignaciones();

            panelRecursos.removeAll();
            for (Recurso recurso : recursos) {
                JPanel filaRecurso = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
                JLabel etiquetaEstado;
                JButton botonLiberar = new JButton("Liberar");

                if (recurso.estaDisponible()) {
                    etiquetaEstado = new JLabel("[" + recurso.getId() + "] Disponible");
                    etiquetaEstado.setForeground(new Color(0, 130, 0));
                    botonLiberar.setEnabled(false);
                } else {
                    Turno turnoAsignado = asignaciones.get(recurso);
                    String idTurno = (turnoAsignado != null) ? turnoAsignado.getId() : "N/D";
                    etiquetaEstado = new JLabel("[" + recurso.getId() + "] Atendiendo a: " + idTurno);
                    etiquetaEstado.setForeground(Color.RED);
                    botonLiberar.setEnabled(true);
                }

                botonLiberar.addActionListener(e -> controlador.liberarRecurso(recurso));

                filaRecurso.add(etiquetaEstado);
                filaRecurso.add(botonLiberar);
                panelRecursos.add(filaRecurso);
            }

            panelRecursos.revalidate();
            panelRecursos.repaint();
        });
    }
}