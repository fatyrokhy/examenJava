package services;

import java.util.List;

import entity.Client;
import entity.Compte;

public interface ClientService {

    // US1 - Créer un compte principal
    Compte creerComptePrincipal(Client client, String numeroTelephone, String numeroCni, String photoRecto, String photoVerso, String adresse);

    // US2 - Ajouter un compte secondaire
    Compte ajouterCompteSecondaire(Client client, String numeroTelephone, double soldeInitial);

    // US3 - Connexion client
    Client seConnecter(String email, String password);

    // US4 - Consulter solde du compte principal
    double consulterSoldeComptePrincipal(Client client);

    // US5 - Changer un compte secondaire en principal
    void changerComptePrincipal(Client client, Compte compteSecondaire);

    // US8 - Faire un dépôt
    void faireDepot(Compte compteSource, double montant);

    // US9 - Annuler un dépôt (si pas encore retiré)
    boolean annulerDepot(int transactionId);
}
