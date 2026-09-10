import controller.FilaController;
import model.FilaVirtual;
import view.TableroFila;

public class Main {
	public static void main(String[] args) {
   
        FilaVirtual filaVirtual = new FilaVirtual();

        FilaController filaController = new FilaController(filaVirtual);

        TableroFila tableroFila = new TableroFila(filaVirtual, filaController);

        tableroFila.display();
    }
}
