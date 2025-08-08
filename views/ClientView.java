package views;

import services.ClientService;
import java.util.Scanner;

import entity.Client;
import entity.Compte;

public class ClientView {
    private final ClientService clientService;
    private final Scanner scanner = new Scanner(System.in);

    public ClientView(ClientService clientService) {
        this.clientService = clientService;
    }

    // US1 - Créer un compte principal
    public void creerComptePrincipal() {
        System.out.println("=== Création de compte principal ===");
        System.out.print("Nom : ");
        String nom = scanner.nextLine();
        System.out.print("Prénom : ");
        String prenom = scanner.nextLine();
        System.out.print("Numéro téléphone : ");
        String numero = scanner.nextLine();
        System.out.print("Numéro CNI : ");
        String cni = scanner.nextLine();
        System.out.print("Photo Recto : ");
        String photoRecto = scanner.nextLine();
        System.out.print("Photo Verso : ");
        String photoVerso = scanner.nextLine();
        System.out.print("Adresse : ");
        String adresse = scanner.nextLine();

        Client client = new Client();
        client.setNom(nom);
        client.setPrenom(prenom);

        Compte compte = clientService.creerComptePrincipal(client, numero, cni, photoRecto, photoVerso, adresse);
        System.out.println("Compte principal créé : " + compte);
    }

    // US2 - Ajouter un compte secondaire
    public void ajouterCompteSecondaire(Client client) {
        System.out.println("=== Ajout de compte secondaire ===");
        System.out.print("Numéro téléphone : ");
        String numero = scanner.nextLine();
        System.out.print("Solde initial : ");
        double solde = scanner.nextDouble();
        scanner.nextLine(); // Clear buffer

        Compte compte = clientService.ajouterCompteSecondaire(client, numero, solde);
        System.out.println("Compte secondaire ajouté : " + compte);
    }

    // US3 - Connexion client
    public Client connexion() {
        System.out.println("=== Connexion Client ===");
        System.out.print("Email : ");
        String email = scanner.nextLine();
        System.out.print("Mot de passe : ");
        String password = scanner.nextLine();

        Client client = clientService.seConnecter(email, password);
        if (client == null) {
            System.out.println("❌ Identifiants invalides !");
        } else {
            System.out.println("✅ Connexion réussie !");
        }
        return client;
    }
}
