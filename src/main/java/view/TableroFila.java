package view;

import controller.FilaController;
import model.FilaVirtual;
import model.Observer;

public class TableroFila implements Observer {
	private final FilaVirtual filaVirtual;
    private final FilaController filaController;

    public TableroFila(FilaVirtual filaVirtual, FilaController filaController) {
        this.filaVirtual = filaVirtual;
        this.filaController = filaController;
        this.filaVirtual.attach(this);
    }

    public void display() {
        update();
    }

    @Override
    public void update() {
        var usuarios = filaVirtual.getUsuarios();
    }
}
