package repository;

import entity.Compte;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompteRepository {

    // Enregistre un nouveau compte dans la base (compte contient client_id)
    public void save(Compte compte) throws SQLException {
        String sql = "INSERT INTO compte(numero_tel, principal, client_id) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, compte.getNumeroTelephone());
            ps.setBoolean(2, compte.isEstPrincipal());
            ps.setInt(3, compte.getIdClient());
            ps.executeUpdate();
        }
    }

    // Met à jour un compte existant (seulement les colonnes présentes dans la table compte)
    public void update(Compte compte) throws SQLException {
        String sql = "UPDATE compte SET principal = ?, client_id = ? WHERE numero_tel = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, compte.isEstPrincipal());
            ps.setInt(2, compte.getIdClient());
            ps.setString(3, compte.getNumeroTelephone());
            ps.executeUpdate();
        }
    }

    // Recherche un compte par numéro de téléphone (jointure pour récupérer les infos client)
    public Compte findByNumeroTelephone(String numero) throws SQLException {
        String sql = "SELECT c.id, c.numero_tel, c.principal, c.client_id, " +
                     "cl.nom, cl.prenom, cl.adresse, cl.telephone AS client_telephone, cl.numero_cni, cl.photo_recto, cl.photo_verso " +
                     "FROM compte c " +
                     "JOIN client cl ON c.client_id = cl.id " +
                     "WHERE c.numero_tel = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, numero);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCompte(rs);
                }
            }
        }
        return null;
    }

    // Recherche le compte principal d’un client (on utilise le numéro du compte pour trouver s'il est principal)
    public Compte findPrincipalByNumeroTelephone(String numero) throws SQLException {
        String sql = "SELECT c.id, c.numero_tel, c.principal, c.client_id, " +
                     "cl.nom, cl.prenom, cl.adresse " +
                     "FROM compte c JOIN client cl ON c.client_id = cl.id " +
                     "WHERE c.numero_tel = ? AND c.principal = TRUE";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, numero);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToCompte(rs);
                }
            }
        }
        return null;
    }

    // Récupère tous les comptes d’un client identifié par le numéro de téléphone du client
    public List<Compte> findAllByClient(String clientTelephone) throws SQLException {
        List<Compte> comptes = new ArrayList<>();
        String sql = "SELECT c.id, c.numero_tel, c.principal, c.client_id, cl.nom, cl.prenom, cl.adresse " +
                     "FROM compte c JOIN client cl ON c.client_id = cl.id " +
                     "WHERE cl.telephone = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, clientTelephone);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    comptes.add(mapResultSetToCompte(rs));
                }
            }
        }
        return comptes;
    }

    // Mapper un ResultSet en Compte (remplit aussi quelques infos client pour l'affichage)
    private Compte mapResultSetToCompte(ResultSet rs) throws SQLException {
        Compte compte = new Compte();
        // Si ta classe Compte a un champ id, ajoute le setter correspondant (cf. commentaire plus bas)
        try {
            int id = rs.getInt("id");
            // compte.setId(id); // décommente si Compte possède setId(int)
        } catch (SQLException ignored) {}

        compte.setNumeroTelephone(rs.getString("numero_tel"));
        compte.setEstPrincipal(rs.getBoolean("principal"));
        compte.setIdClient(rs.getInt("client_id"));

        // Infos client (optionnelles dans Compte pour faciliter l'affichage)
        compte.setNom(rs.getString("nom"));
        compte.setPrenom(rs.getString("prenom"));
        compte.setAdresse(rs.getString("adresse"));

        return compte;
    }
}
