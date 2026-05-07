package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection conectar() {
        try {
            String url = "jdbc:oracle:thin:@localhost:1521:orcl";
            String user = "cris";
            String pass = "cris123";

            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("🔥 Conectado a Oracle");
            return con;

        } catch (Exception e) {
            System.out.println("❌ Error de conexión");
            e.printStackTrace();
            return null;
        }
    }
}