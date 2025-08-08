package views;

import services.ServiceCommercialService;
import java.util.List;
import java.util.Scanner;

import entity.Compte;
import entity.Transaction;

public class ServiceCommercialView {
    private final ServiceCommercialService serviceCommercialService;
    private final Scanner scanner = new Scanner(System.in);

    public ServiceCommercialView(ServiceCommercialService serviceCommercialService) {
        this.serviceCommercialService = serviceCommercialService;
    }

    // US6 - Rechercher compte par numéro
    public void rechercherCompte() {
        System.out.print("Numéro de téléphone : ");
        String numero = scanner.nextLine();

        Compte compte = serviceCommercialService.rechercherCompteParNumero(numero);
        if (compte != null) {
            System.out.println("Compte trouvé : " + compte);
            double solde = serviceCommercialService.consulterSoldeCompte(compte);
            System.out.println("Solde : " + solde);

            List<Transaction> transactions = serviceCommercialService.consulterDernieresTransactions(compte);
            transactions.forEach(System.out::println);
        } else {
            System.out.println("Aucun compte trouvé.");
        }
    }
}
