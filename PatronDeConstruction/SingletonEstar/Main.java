import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try {
            // Obtenir l'instance unique
            DatabaseConnection db = DatabaseConnection.getInstance();
            
            // Utiliser la connexion
            Connection conn = db.getConnection();
            
            // Exécuter une requête
            var statement = conn.createStatement();
            var resultSet = statement.executeQuery("SELECT * FROM articles");
            
            // Traiter les résultats...
            while (resultSet.next()) {
                System.out.println("Article: " + resultSet.getString("titre"));
            }
            
            // Ne pas fermer la connexion ici pour la réutiliser
            // db.closeConnection(); // À appeler seulement à la fin de l'appli
            
        } catch (SQLException e) {
            System.err.println(" Erreur SQL: " + e.getMessage());
        }
    }
}