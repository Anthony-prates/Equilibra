package equilibra.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DatabaseConnection {

    private static final String CONFIG_PATH = "config/database.properties";
    private static String url;
    private static String user;
    private static String password;

    static {
        carregarConfiguracao();
    }

    private DatabaseConnection() {
    }

    private static void carregarConfiguracao() {
        Properties props = new Properties();
        try (InputStream input = new FileInputStream(CONFIG_PATH)) {
            props.load(input);
            url = props.getProperty("db.url");
            user = props.getProperty("db.user");
            password = props.getProperty("db.password");
        } catch (IOException ex) {
            throw new RuntimeException(
                    "Não foi possível carregar " + CONFIG_PATH + ". Verifique se o arquivo existe na raiz do projeto.",
                    ex);
        }
    }

    public static Connection getConnection() throws SQLException {
        if (url == null || user == null || password == null) {
            throw new SQLException("Configuração do banco de dados incompleta.");
        }
        return DriverManager.getConnection(url, user, password);
    }
}
