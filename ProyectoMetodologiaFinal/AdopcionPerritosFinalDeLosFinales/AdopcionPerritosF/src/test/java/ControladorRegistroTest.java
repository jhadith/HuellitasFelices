/*import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.bson.Document;
import java.nio.file.*;

import Controlador.ControladorRegistro;
import Vista.VistaRegistro;
import static com.mongodb.internal.connection.tlschannel.util.Util.assertTrue;
import static org.bson.assertions.Assertions.assertNotNull;

public class ControladorRegistroTest {
    ControladorRegistro controlador;
    VistaRegistro vista;

    @BeforeEach
    public void setUp() throws Exception {
        vista = new VistaRegistro();
        controlador = new ControladorRegistro(vista);

        // Simular presencia de imagen
        String nombreSan = "firulais";
        Path carpetaMascota = Paths.get(System.getProperty("user.dir"), "imagenes_mascotas", nombreSan);
        Files.createDirectories(carpetaMascota);
        Files.createFile(carpetaMascota.resolve("firulais_123456.png"));
    }

    @AfterEach
    public void tearDown() throws Exception {
        vista = null;
        controlador = null;
    }

    @Test
    public void testCrearMascota() {
        vista.txtNombre1.setText("Firulais");
        vista.radioMacho1.setSelected(true);
        vista.spAge1.setValue(4);
        vista.txtDescripcion1.setText("Perro juguetón.");

        controlador.guardarRegistro();
        Document filtro = new Document("Nombre", "Firulais");
        assertNotNull(controlador.mongo.buscar(filtro));
    }

    @Test
    public void testActualizarMascota() {
        // Primero crea la mascota
        vista.txtNombre1.setText("Firulais");
        vista.radioMacho1.setSelected(true);
        vista.spAge1.setValue(4);
        vista.txtDescripcion1.setText("Juguetón.");
        controlador.guardarRegistro();

        // Ahora selecciona y modifica
        Document filtro = new Document("Nombre", "Firulais");
        Document original = controlador.mongo.buscar(filtro);

        vista.tablaDatos1.setRowSelectionInterval(0, 0);
        vista.txtDescripcion1.setText("Muy juguetón.");
        controlador.actualizarRegistro();

        Document actualizado = controlador.mongo.buscar(filtro);
        assertEquals("Muy juguetón.", actualizado.getString("Descripcion"));
    }

    @Test
    public void testExportarRegistrosXML() {
        controlador.exportarRegistrosXML();
        assertTrue(Files.exists(Paths.get("mascotas.xml")));
    }
}
*/