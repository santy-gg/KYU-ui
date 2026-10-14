package controller;

import model.KYU;
import model.Recurso;
import model.Observer;
import view.KyuView;

import javax.swing.*;
import java.util.List;

public class KyuController implements Observer {

    private final KYU kyu;
    private KyuView vista;
    private int contadorTurnosGenerados = 1;

    public KyuController(KYU kyu) {
        this.kyu = kyu;
        this.kyu.attach(this);
        this.kyu.getCoordinador().attach(this);
    }

    public void setVista(KyuView vista) {
        this.vista = vista;
    }

    public void despachar() {
        kyu.despachar();
    }

    public void agregarTurno(String idTurno) {
        kyu.agregarTurno(idTurno);
    }

    public void liberarRecurso(Recurso recurso) {
        kyu.getCoordinador().liberar(recurso);
    }

    public int getSiguienteNumeroTurno() {
        return contadorTurnosGenerados++;
    }

    @Override
    public void update() {
        if (vista == null) {
            return;
        }

        SwingUtilities.invokeLater(() -> {
            boolean hayTurnos = !kyu.getTurnosEnEspera().isEmpty();
            List<Recurso> recursos = kyu.getCoordinador().getRecursos();
            boolean hayRecursoLibre = recursos.stream().anyMatch(Recurso::estaDisponible);

            // se habilita el botón solo si hay turnos y al menos un puesto disponible
            vista.setDespachoHabilitado(hayTurnos && hayRecursoLibre);
        });
    }
}
