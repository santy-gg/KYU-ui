import model.CoordinadorDespacho;
import model.KYU;
import model.KyuFactory;
import model.Inicializador;
import controller.KyuController;
import view.KyuView;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        try {
            KYU kyu = Inicializador.inicializar();

            KyuController controlador = new KyuController(kyu);
            KyuView vista = new KyuView(kyu, controlador);
            controlador.setVista(vista);

            vista.display();
            controlador.update();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}