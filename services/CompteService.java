package services;

import entity.Client;
import entity.Compte;
import repository.ClientRepository;
import repository.CompteRepository;

import java.sql.SQLException;
import java.util.List;

public class CompteService {

    private final CompteRepository compteRepository = new CompteRepository();
    private final ClientRepository clientRepository = new ClientRepository();

    /**
     * Crée un compte principal avec création préalable du client.
     * Vérifie qu'il n'existe pas déjà un compte principal pour ce numéro de téléphone.
     */
    public void creerComptePrincipal(Compte compte, Client client) throws SQLException {
        // Vérifier si un compte principal existe déjà avec ce numéro de téléphone
        Compte existant = compteRepository.findPrincipalByNumeroTelephone(compte.getNumeroTelephone());
        if (existant != null) {
            throw new SQLException("Un compte principal existe déjà pour ce numéro.");
        }

        // Créer le client et récupérer son id
        int idClient = clientRepository.creerClient(client);

        // Associer le compte au client
        compte.setIdClient(idClient);
        compte.setEstPrincipal(true);
        compte.setSolde(0);

        // Enregistrer le compte
        compteRepository.save(compte);
    }

    /**
     * Crée un compte secondaire avec éventuellement un solde initial.
     * Si soldeInitial > 0, effectue un transfert retrait sur le compte principal et dépôt sur secondaire.
     */
    public void creerCompteSecondaire(String numeroTelephone, double soldeInitial) throws SQLException {
        // Créer compte secondaire sans infos personnelles (simplifié)
        Compte compteSecondaire = new Compte();
        compteSecondaire.setNumeroTelephone(numeroTelephone);
        compteSecondaire.setEstPrincipal(false);
        compteSecondaire.setSolde(0);
        compteRepository.save(compteSecondaire);

        if (soldeInitial > 0) {
            // Récupérer compte principal associé
            Compte principal = compteRepository.findPrincipalByNumeroTelephone(numeroTelephone);
            if (principal == null) {
                throw new SQLException("Aucun compte principal trouvé pour effectuer le transfert.");
            }
            // Mise à jour des soldes (transfert)
            principal.setSolde(principal.getSolde() - soldeInitial);
            compteRepository.update(principal);

            compteSecondaire.setSolde(soldeInitial);
            compteRepository.update(compteSecondaire);

            // TODO: Ajouter les transactions associées dans une table transactions (pas montré ici)
        }
    }

    /**
     * Recherche un compte par numéro de téléphone (renvoie principal ou secondaire).
     */
    public Compte getCompteParNumero(String numero) throws SQLException {
        return compteRepository.findByNumeroTelephone(numero);
    }

    /**
     * Change un compte secondaire en principal.  
     * Définit que tous les autres comptes sont secondaires.
     */
    public void changerCompteSecondaireEnPrincipal(String numero) throws SQLException {
        List<Compte> comptesClient = compteRepository.findAllByClient(numero);
        for (Compte c : comptesClient) {
            if (c.getNumeroTelephone().equals(numero)) {
                c.setEstPrincipal(true);
                compteRepository.update(c);
            } else if (c.isEstPrincipal()) {
                c.setEstPrincipal(false);
                compteRepository.update(c);
            }
        }
    }

    // Autres méthodes pour transactions, consultation, annulation etc. à ajouter ici
}
