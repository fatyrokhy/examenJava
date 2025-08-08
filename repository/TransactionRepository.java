package repository;

import entity.Transaction;
import enums.TypeTransaction;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TransactionRepository {

    /**
     * Récupère les N dernières transactions d'un compte, triées par date décroissante.
     */
    public List<Transaction> findDernieresTransactions(String numeroTelephone, int n) throws SQLException {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE numero_telephone_compte = ? ORDER BY date DESC LIMIT ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, numeroTelephone);
            ps.setInt(2, n);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    transactions.add(mapResultSetToTransaction(rs));
                }
            }
        }
        return transactions;
    }

    /**
     * Récupère les transactions filtrées par date début/fin et type.
     * Les dates peuvent être null, le type aussi.
     */
    public List<Transaction> findTransactionsFiltrees(String numeroTelephone, Date dateDebut, Date dateFin, TypeTransaction type) throws SQLException {
        List<Transaction> transactions = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM transactions WHERE numero_telephone_compte = ?");
        if (dateDebut != null) {
            sql.append(" AND date >= ?");
        }
        if (dateFin != null) {
            sql.append(" AND date <= ?");
        }
        if (type != null) {
            sql.append(" AND type = ?");
        }
        sql.append(" ORDER BY date DESC");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            int idx = 1;
            ps.setString(idx++, numeroTelephone);
            if (dateDebut != null) {
                ps.setTimestamp(idx++, new Timestamp(dateDebut.getTime()));
            }
            if (dateFin != null) {
                ps.setTimestamp(idx++, new Timestamp(dateFin.getTime()));
            }
            if (type != null) {
                ps.setString(idx++, type.name());
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    transactions.add(mapResultSetToTransaction(rs));
                }
            }
        }
        return transactions;
    }

    private Transaction mapResultSetToTransaction(ResultSet rs) throws SQLException {
        Transaction transaction = new Transaction();
        transaction.setId(rs.getInt("id"));
        transaction.setNumeroTelephoneCompte(rs.getString("numero_telephone_compte"));
        transaction.setDate(rs.getTimestamp("date"));
        transaction.setMontant(rs.getDouble("montant"));
        transaction.setType(TypeTransaction.valueOf(rs.getString("type")));
        transaction.setAnnulee(rs.getBoolean("annulee"));
        return transaction;
    }
}
