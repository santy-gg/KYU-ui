import model.CoordinadorDespacho;
import model.KYU;
import model.KyuFactory;
import controller.KyuController;
import view.KyuView;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) {
    	try {
    		CoordinadorDespacho coordinador = new CoordinadorDespacho();
            KyuFactory factory = new KyuFactory();
            KYU kyu = factory.create("config.properties", coordinador);

            Path rutaRecursos = Path.of("recursos.txt");
            if (Files.exists(rutaRecursos)) {
                List<String> lineas = Files.readAllLines(rutaRecursos);
                for (String linea : lineas) {
                    String idRecurso = linea.trim();
                    if (!idRecurso.isEmpty()) {
                        kyu.registrarRecurso(idRecurso);
                    }
                }
            }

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