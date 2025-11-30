import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//  Classe FINALE - ne peut pas être héritée
public final class DatabaseConnection {
    
    //  Instance FINALE - référence immuable vers l'instance unique
    private static final DatabaseConnection INSTANCE = new DatabaseConnection();
    
    //  Champs FINALS pour la configuration - valeurs immuables
    private final String URL = "jdbc:mysql://localhost:3306/monblog";
    private final String USERNAME = "root";
    private final String PASSWORD = "";
    
    private Connection connection;
    
    //  Constructeur PRIVÉ - empêche l'instanciation externe
    private DatabaseConnection() {
        initializeConnection();
    }
    
    //  Méthode FINALE - ne peut pas être redéfinie dans d'éventuelles sous-classes
    public static final DatabaseConnection getInstance() {
        return INSTANCE;
    }
    
    private void initializeConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println(" Connexion à la base de données établie");
        } catch (ClassNotFoundException e) {
            System.err.println(" Driver JDBC non trouvé: " + e.getMessage());
            throw new RuntimeException("Driver non disponible", e);
        } catch (SQLException e) {
            System.err.println(" Erreur de connexion: " + e.getMessage());
            throw new RuntimeException("Échec de la connexion", e);
        }
    }
    
    // Méthode FINALE pour obtenir la connexion
    public final Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                reconnect();
            }
            return connection;
        } catch (SQLException e) {
            reconnect();
            return connection;
        }
    }
    
    //  Méthode FINALE pour fermer la connexion
    public final void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("🔌 Connexion fermée");
            }
        } catch (SQLException e) {
            System.err.println(" Erreur lors de la fermeture: " + e.getMessage());
        }
    }
    
    private void reconnect() {
        try {
            this.connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println(" Reconnexion réussie");
        } catch (SQLException e) {
            System.err.println(" Échec de la reconnexion: " + e.getMessage());
            throw new RuntimeException("Impossible de se reconnecter", e);
        }
    }
}