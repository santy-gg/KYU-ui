import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import model.FilaVirtual;

class AppTest {
    @Test
    void testCoreDisponible() {
        FilaVirtual fila = new FilaVirtual();
        assertNotNull(fila);
    }
}