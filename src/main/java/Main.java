import controller.FilaController;
import model.FilaVirtual;
import view.TableroFila;

import javax.swing.SwingUtilities;

public class Main {
	public static void main(String[] args) {
   
		SwingUtilities.invokeLater(() -> {
			
	        FilaVirtual filaVirtual = new FilaVirtual();
	
	        FilaController filaController = new FilaController(filaVirtual);
	
	        TableroFila tableroFila = new TableroFila(filaVirtual, filaController);
	
	        tableroFila.display();
			});
    }
}
