package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class BaseDatos {

    private static final String URL = "jdbc:mysql://localhost:3306/cafeteria";
    private static final String USUARIO = "root";
    private static final String CLAVE = "INGRESA_TU_CLAVE";

    public static String probarConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection con = DriverManager.getConnection(URL, USUARIO, CLAVE);
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT 1")) {
                if (rs.next()) {
                    return "Conexión a la base de datos exitosa.";
                }
                return "La conexión abrió, pero la consulta de prueba no devolvió datos.";
            }
        } catch (ClassNotFoundException e) {
            return "Error: no se encontró el driver de MySQL. Revisa que el jar esté en la carpeta lib.";
        } catch (SQLException e) {
            return "Error al conectar con la base de datos: " + e.getMessage();
        }
    }
}