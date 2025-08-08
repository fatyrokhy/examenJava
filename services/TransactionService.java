package services;

import entity.Transaction;
import enums.TypeTransaction;
import repository.TransactionRepository;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

public class TransactionService {

    private final TransactionRepository transactionRepository = new TransactionRepository();

    /**
     * Récupère les N dernières transactions d'un compte donné.
     */
    public List<Transaction> getDernieresTransactions(String numeroTelephone, int n) throws SQLException {
        return transactionRepository.findDernieresTransactions(numeroTelephone, n);
    }

    /**
     * Récupère les transactions filtrées par date début/fin et type.
     * Les paramètres date peuvent être null (pas de filtre).
     * Le type peut être null (pas de filtre).
     */
    public List<Transaction> getTransactionsFiltrees(String numeroTelephone, Date dateDebut, Date dateFin, TypeTransaction type) throws SQLException {
        return transactionRepository.findTransactionsFiltrees(numeroTelephone, dateDebut, dateFin, type);
    }

    // Ajoute ici d'autres méthodes pour création, annulation, etc.
}
