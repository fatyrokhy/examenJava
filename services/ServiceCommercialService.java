package services;

import java.util.List;

import entity.Compte;
import entity.Transaction;

import java.util.Date;

public interface ServiceCommercialService {

    // US6 - Rechercher un compte par numéro
    Compte rechercherCompteParNumero(String numeroTelephone);

    // US6 - Consulter solde d’un compte
    double consulterSoldeCompte(Compte compte);

    // US6 - Consulter les 10 dernières transactions
    List<Transaction> consulterDernieresTransactions(Compte compte);

    // US6 - Rechercher transactions par date ou type
    List<Transaction> rechercherTransactions(Compte compte, Date dateDebut, Date dateFin, String typeTransaction, int page, int taillePage);
}
