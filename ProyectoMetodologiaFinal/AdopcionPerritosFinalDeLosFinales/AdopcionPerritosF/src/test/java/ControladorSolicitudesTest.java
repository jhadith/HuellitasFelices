/*import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import javax.swing.table.DefaultTableModel;
import org.bson.Document;

import Controlador.ControladorSolicitudes;
import Vista.VistaSolicitudes;
import Modelo.ConexionMongo;

public class ControladorSolicitudesTest {
    ControladorSolicitudes controlador;
    VistaSolicitudes vista;
    ConexionMongo mongoSolicitudes;

    @BeforeEach
    public void setUp() {
        vista = new VistaSolicitudes();
        controlador = new ControladorSolicitudes(vista);
        mongoSolicitudes = new ConexionMongo("registroSolicitudes");

        // Simula una solicitud
        Document solicitud = new Document("NombreMascota", "Firulais").append("Usuario", "usuariotest");
        mongoSolicitudes.guardar(solicitud);

        DefaultTableModel modelo = (DefaultTableModel) vista.tablaSolicitudes.getModel();
        modelo.addRow(new Object[]{"Firulais", "4", "Macho", "Juguetón", "usuariotest", "Prueba", "usuariotest@espe.edu.ec", ""});
        vista.tablaSolicitudes.setRowSelectionInterval(0, 0);
    }

    @Test
    public void testAceptarSolicitud() {
        controlador.aceptarSolicitud();
        Document filtro = new Document("NombreMascota", "Firulais").append("Usuario", "usuariotest");
        assertNull(mongoSolicitudes.buscar(filtro));
    }

    @Test
    public void testRechazarSolicitud() {
        // Vuelve a crear la solicitud para rechazarla
        Document solicitud2 = new Document("NombreMascota", "Firulais").append("Usuario", "usuariotest");
        mongoSolicitudes.guardar(solicitud2);

        vista.tablaSolicitudes.setRowSelectionInterval(0, 0);
        controlador.rechazarSolicitud();
        Document filtro = new Document("NombreMascota", "Firulais").append("Usuario", "usuariotest");
        assertNull(mongoSolicitudes.buscar(filtro));
    }
}
*/