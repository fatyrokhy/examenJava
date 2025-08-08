package entity;

public class Compte {

    private String numeroTelephone;
    private boolean estPrincipal;
    private String numCarteIdentite;
    private String photoRecto;
    private String photoVerso;
    private double solde;

    // Champs liés au client (pour faciliter la vue)
    private int idClient;       // FK vers client
    private String nom;
    private String prenom;
    private String adresse;

    public Compte() {}

    public Compte(String numeroTelephone, String numCarteIdentite, String photoRecto, String photoVerso,
                  String nom, String prenom, String adresse) {
        this.numeroTelephone = numeroTelephone;
        this.estPrincipal = true; // Compte principal
        this.numCarteIdentite = numCarteIdentite;
        this.photoRecto = photoRecto;
        this.photoVerso = photoVerso;
        this.solde = 0.0;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
    }

    // Getters & setters

    public String getNumeroTelephone() { return numeroTelephone; }
    public void setNumeroTelephone(String numeroTelephone) { this.numeroTelephone = numeroTelephone; }

    public boolean isEstPrincipal() { return estPrincipal; }
    public void setEstPrincipal(boolean estPrincipal) { this.estPrincipal = estPrincipal; }

    public String getNumCarteIdentite() { return numCarteIdentite; }
    public void setNumCarteIdentite(String numCarteIdentite) { this.numCarteIdentite = numCarteIdentite; }

    public String getPhotoRecto() { return photoRecto; }
    public void setPhotoRecto(String photoRecto) { this.photoRecto = photoRecto; }

    public String getPhotoVerso() { return photoVerso; }
    public void setPhotoVerso(String photoVerso) { this.photoVerso = photoVerso; }

    public double getSolde() { return solde; }
    public void setSolde(double solde) { this.solde = solde; }

    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    @Override
    public String toString() {
        return (estPrincipal ? "[PRINCIPAL]" : "[SECONDAIRE]") + " Compte " + numeroTelephone +
               " | Nom: " + nom + " " + prenom +
               " | Solde: " + solde + " FCFA";
    }
}
