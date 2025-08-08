package entity;

import enums.TypeTransaction;

import java.util.Date;

public class Transaction {

    private int id;
    private String numeroTelephoneCompte;
    private Date date;
    private double montant;
    private TypeTransaction type;
    private boolean annulee;

    public Transaction() {}

    public Transaction(int id, String numeroTelephoneCompte, Date date, double montant, TypeTransaction type, boolean annulee) {
        this.id = id;
        this.numeroTelephoneCompte = numeroTelephoneCompte;
        this.date = date;
        this.montant = montant;
        this.type = type;
        this.annulee = annulee;
    }

    // Getters et setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNumeroTelephoneCompte() {
        return numeroTelephoneCompte;
    }

    public void setNumeroTelephoneCompte(String numeroTelephoneCompte) {
        this.numeroTelephoneCompte = numeroTelephoneCompte;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public TypeTransaction getType() {
        return type;
    }

    public void setType(TypeTransaction type) {
        this.type = type;
    }

    public boolean isAnnulee() {
        return annulee;
    }

    public void setAnnulee(boolean annulee) {
        this.annulee = annulee;
    }

    @Override
    public String toString() {
        return "Transaction #" + id +
               " | Compte: " + numeroTelephoneCompte +
               " | Date: " + date +
               " | Montant: " + montant +
               " | Type: " + type +
               " | Annulée: " + (annulee ? "Oui" : "Non");
    }
}
