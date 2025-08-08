package views;

import entity.Transaction;
import enums.TypeTransaction;
import services.TransactionService;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class TransactionView {

    private TransactionService transactionService = new TransactionService();
    private Scanner scanner = new Scanner(System.in);
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public void afficherDernieresTransactions(String numeroTelephone) throws SQLException {
        System.out.println("\n--- 10 dernières transactions ---");
        List<Transaction> transactions = transactionService.getDernieresTransactions(numeroTelephone, 10);
        if (transactions.isEmpty()) {
            System.out.println("Aucune transaction trouvée.");
        } else {
            transactions.forEach(t -> System.out.println(t));
        }
    }

    public void afficherTransactionsFiltrees(String numeroTelephone) throws SQLException {
        System.out.println("\n--- Recherche des transactions ---");
        System.out.println("Filtrer par date (format dd/MM/yyyy) ou laisser vide pour ignorer:");
        System.out.print("Date début (inclus): ");
        String dateDebutStr = scanner.nextLine();
        System.out.print("Date fin (inclus): ");
        String dateFinStr = scanner.nextLine();

        Date dateDebut = null;
        Date dateFin = null;

        try {
            if (!dateDebutStr.isEmpty())
                dateDebut = sdf.parse(dateDebutStr);
            if (!dateFinStr.isEmpty())
                dateFin = sdf.parse(dateFinStr);
        } catch (ParseException e) {
            System.out.println("Format de date invalide.");
            return;
        }

        System.out.println("Filtrer par type (PAIEMENT, TRANSFERT_DEPOSIT, TRANSFERT_RETRAIT) ou laisser vide:");
        String typeStr = scanner.nextLine();
        TypeTransaction type = null;
        if (!typeStr.isEmpty()) {
            try {
                type = TypeTransaction.valueOf(typeStr);
            } catch (IllegalArgumentException e) {
                System.out.println("Type invalide.");
                return;
            }
        }

        List<Transaction> transactions = transactionService.getTransactionsFiltrees(numeroTelephone, dateDebut, dateFin, type);
        if (transactions.isEmpty()) {
            System.out.println("Aucune transaction trouvée pour ces critères.");
        } else {
            transactions.forEach(t -> System.out.println(t));
        }
    }
}
