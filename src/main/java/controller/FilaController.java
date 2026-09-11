package controller;

import model.FilaVirtual;
import model.Observer;
import model.Usuario;

public class FilaController implements Observer {
	private final FilaVirtual filaVirtual;

    public FilaController(FilaVirtual filaVirtual) {
        this.filaVirtual = filaVirtual;
        this.filaVirtual.attach(this);
    }

    public void handleIngresar(String id) {
    	if (id != null && !id.isBlank()) {
            Usuario usuario = new Usuario(id.trim());
            filaVirtual.ingresarUsuario(usuario);
        }
    }

    @Override
    public void update() {

    }
}
