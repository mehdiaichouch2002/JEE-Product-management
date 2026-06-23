package dao;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * COUCHE MÉTIER (dao) — connexion unique à la base (patron Singleton).
 *
 * Le pilote est chargé une seule fois (Class.forName) et la connexion
 * est créée une seule fois, puis réutilisée partout via getConnection().
 */
public class SingletonConnection {

    private static Connection connection;

    // Bloc statique : exécuté une fois, au chargement de la classe.
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3307/DB_CAT", "root", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        return connection;
    }
}
