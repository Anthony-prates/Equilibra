import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class ConectaDAO {

    public Connection connectDB() {
        Connection conn = null;

        try {
            Properties props = new Properties();
            props.load(new FileInputStream("config/database.properties"));

            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String password = props.getProperty("db.password");

            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception erro) {
            System.err.println("Erro ConectaDAO: " + erro.getMessage());
        }

        return conn;
    }
}
