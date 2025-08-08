package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static Connection connection;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                // URL de connexion MySQL
                String url = "jdbc:mysql://localhost:3306/maxit221";
                String user = "root"; 
                String password = ""; 

                connection = DriverManager.getConnection(url, user, password);
                System.out.println("Connexion réussie à MySQL !");
            } catch (ClassNotFoundException e) {
                System.out.println("Driver MySQL introuvable : " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Erreur de connexion MySQL : " + e.getMessage());
            }
        }
        return connection;
    }
}
