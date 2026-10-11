import model.KYU;
import model.KyuFactory;
import controller.KyuController;
import view.KyuView;

public class Main {

    public static void main(String[] args) {
        KyuFactory factory = new KyuFactory();
        KYU kyu = factory.create("config.properties");

        kyu.registrarRecurso("R1");
        kyu.registrarRecurso("R2");
        kyu.registrarRecurso("R3");

        kyu.agregarTurno("T1");
        kyu.agregarTurno("T2");
        kyu.agregarTurno("T3");

        KyuController controlador = new KyuController(kyu);
        KyuView vista = new KyuView(kyu, controlador);
        controlador.setVista(vista);

        vista.display();
        controlador.update();
    }
}