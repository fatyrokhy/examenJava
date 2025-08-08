package repository;

import entity.Client;
import java.sql.*;

public class ClientRepository {

    public int creerClient(Client client) throws SQLException {
        String sql = "INSERT INTO client (nom, prenom, adresse, telephone, mot_de_passe, photo_recto, photo_verso) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?) RETURNING id";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, client.getNom());
            ps.setString(2, client.getPrenom());
            ps.setString(3, client.getAdresse());
            ps.setString(4, client.getTelephone());
            ps.setString(5, client.getmot_de_passe());  // mot de passe
            ps.setString(6, client.getPhotoRecto());
            ps.setString(7, client.getPhotoVerso());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }
        throw new SQLException("Erreur lors de la création du client");
    }
}
