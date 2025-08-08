package views;

import services.CompteService;
import entity.Client;
import entity.Compte;
import java.util.Scanner;
import java.sql.SQLException;

public class ConsoleView {
    private CompteService compteService = new CompteService();
    private Scanner sc = new Scanner(System.in);

    public void menu() {
        while(true) {
            System.out.println("\n=== Menu Principal ===");
            System.out.println("1. Créer compte principal");
            System.out.println("2. Créer compte secondaire");
            System.out.println("3. Connexion client");
            System.out.println("4. Quitter");
            System.out.print("Votre choix : ");
            String choix = sc.nextLine();

            try {
                switch (choix) {
                    case "1": creerComptePrincipal(); break;
                    case "2": creerCompteSecondaire(); break;
                    case "3": connexionClient(); break;
                    case "4": System.out.println("Au revoir !"); System.exit(0);
                    default: System.out.println("Choix invalide.");
                }
            } catch (SQLException e) {
                System.out.println("Erreur BD : " + e.getMessage());
            }
        }
    }
private void creerComptePrincipal() throws SQLException {
    System.out.println("--- Création Compte Principal ---");
    System.out.print("Numéro téléphone: ");
    String tel = sc.nextLine();
    System.out.print("Numéro carte identité: ");
    String carte = sc.nextLine();
    System.out.print("Photo recto: ");
    String photoR = sc.nextLine();
    System.out.print("Photo verso: ");
    String photoV = sc.nextLine();
    System.out.print("Nom: ");
    String nom = sc.nextLine();
    System.out.print("Prénom: ");
    String prenom = sc.nextLine();
    System.out.print("Adresse: ");
    String adresse = sc.nextLine();
    System.out.print("Mot de passe: ");
    String motDePasse = sc.nextLine(); // récupération du mot de passe

    // Création du client
    Client client = new Client();
    client.setNom(nom);
    client.setPrenom(prenom);
    client.setAdresse(adresse);
    client.setTelephone(tel);
    client.setNumeroCNI(carte);
    client.setPhotoRecto(photoR);
    client.setPhotoVerso(photoV);
    client.setmot_de_passe(motDePasse); // ajout du mot de passe

    // Création du compte
    Compte compte = new Compte();
    compte.setNumeroTelephone(tel);
    compte.setNumCarteIdentite(carte);
    compte.setPhotoRecto(photoR);
    compte.setPhotoVerso(photoV);

    compteService.creerComptePrincipal(compte, client);

    System.out.println("Compte principal créé avec succès !");
}

    private void creerCompteSecondaire() throws SQLException {
        System.out.println("--- Création Compte Secondaire ---");
        System.out.print("Numéro téléphone: ");
        String tel = sc.nextLine();
        System.out.print("Solde initial (0 si aucun): ");
        double soldeInitial = Double.parseDouble(sc.nextLine());

        compteService.creerCompteSecondaire(tel, soldeInitial);
        System.out.println("Compte secondaire créé avec succès !");
    }

    private void connexionClient() throws SQLException {
        System.out.print("Entrez votre numéro de téléphone pour vous connecter : ");
        String tel = sc.nextLine();
        Compte compte = compteService.getCompteParNumero(tel);
        if (compte == null) {
            System.out.println("Compte introuvable.");
            return;
        }
        System.out.println("Bienvenue " + compte.getNom() + " !");
        System.out.println("Solde compte principal : " + compte.getSolde() + " FCFA");

        // Ici tu peux ajouter plus d’options pour voir les transactions, faire dépôt, etc.
    }
}
