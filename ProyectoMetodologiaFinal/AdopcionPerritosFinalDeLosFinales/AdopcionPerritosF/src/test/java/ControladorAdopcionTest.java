/*import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.bson.Document;
import javax.swing.table.DefaultTableModel;
import Controlador.ControladorAdopcion;
import Vista.Adopcion;
import Modelo.ModeloRegistro;
import Modelo.ConexionMongo;
import static org.bson.assertions.Assertions.assertNotNull;
public class ControladorAdopcionTest {
    ControladorAdopcion controlador;
    Adopcion vista;
    @BeforeEach
    public void setUp() {
        vista = new Adopcion();
        controlador = new ControladorAdopcion(vista);

        // Simula filas en la tabla
        DefaultTableModel modelo = (DefaultTableModel) vista.jTable1.getModel();
        modelo.addRow(new Object[]{"Firulais", "4", "Macho"});

        ModeloRegistro.datosUsuario = new Document("Usuario", "usuariotest")
                .append("Apellido", "Prueba")
                .append("Correo", "usuariotest@espe.edu.ec")
                .append("Categoria", "Cliente");
    }

    @Test
    public void testPostularMascota() {
        vista.jTable1.setRowSelectionInterval(0, 0);
        vista.jTextField1.setText("Perro jugueton.");
        controlador.postularMascota();

        ConexionMongo mongoSolicitudes = new ConexionMongo("registroSolicitudes");
        Document filtro = new Document("Usuario", "usuariotest").append("NombreMascota", "Firulais");
        assertNotNull(mongoSolicitudes.buscar(filtro));
    }
}
*/