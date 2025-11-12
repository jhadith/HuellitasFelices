/*
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.bson.Document;

// Puedes importar clases reales si están en el proyecto.
import Controlador.ControladorInicioSesion;
import Vista.VistaInicioSesion;
import static org.bson.assertions.Assertions.assertNotNull;

public class ControladorInicioSesionTest {

    VistaInicioSesion vista;
    ControladorInicioSesion controlador = new ControladorInicioSesion(vista);

    @BeforeAll
    public static void setUpClass() {
        // Configuración global si es necesario (BD, entorno...)
    }
    @AfterAll
    public static void tearDownClass() {
        // Limpieza global si es necesario
    }
    @BeforeEach
    public void setUp() {
        vista = new VistaInicioSesion();
        controlador = new ControladorInicioSesion(vista);
    }

    @AfterEach
    public void tearDown() {
        vista = null;
        controlador = null;
    }

    @Test
    public void testLoginAdmin() {
        // Prepara credenciales
        vista.txtUsuario.setText("admin");
        vista.txtClave.setText("admin");

        // Ejecuta login
        controlador.MetodoIngreso();

        // Valida que los campos de login se limpian después de login exitoso
        assertEquals("", vista.txtUsuario.getText());
        assertEquals("", vista.txtClave.getText());
    }

    @Test
    public void testRegistroUsuario() {
        vista.txtNombre.setText("usuariotest");
        vista.txtApellido.setText("Prueba");
        vista.txtClaveR.setText("clave123");
        vista.txtCorreoR.setText("usuario@espe.edu.ec");

        controlador.MetodoRegistro();

        // Comprueba que el usuario fue registrado en la BD
        Document filtro = new Document("Usuario", "usuariotest");
        Document resultado = controlador.mongo.buscar(filtro);
        assertNotNull(resultado);
        assertEquals("usuariotest", resultado.getString("Usuario"));
        assertEquals("Prueba", resultado.getString("Apellido"));
        assertEquals("Cliente", resultado.getString("Categoria"));
    }

    @Test
    public void testLoginFallido() {
        vista.txtUsuario.setText("noexiste");
        vista.txtClave.setText("errada");

        controlador.MetodoIngreso();

        // Después de intento fallido, espera que campos conserven datos o muestra alerta.
        assertEquals("noexiste", vista.txtUsuario.getText());
        assertEquals("errada", vista.txtClave.getText());
        // O puedes validar que no ocurre limpieza ni cambio de ventana
    }
}
*/