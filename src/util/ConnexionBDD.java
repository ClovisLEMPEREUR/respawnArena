// Squelette de `src/util/ConnexionBDD.java` (à compléter par les étudiants)

package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnexionBDD {

    // TODO : Adapter les paramètres de connexion à votre serveur MySQL local
    private static final String URL = "jdbc:mysql://localhost:3306/respawn_arena?serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private static Connection connexion = null;

    private ConnexionBDD() {}

    public static Connection getConnexion() {
        try {
            if (connexion == null || connexion.isClosed()) {
                connexion = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (SQLException e) {
            System.err.println("Erreur de connexion à la base de données : " + e.getMessage());
        }
        return connexion;
    }
}