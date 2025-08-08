package entity;

public class Client {
    private int id;
    private String nom;
    private String prenom;
    private String adresse;
    private String telephone;
    private String numeroCNI;
    private String photoRecto;
    private String photoVerso;
    private String mot_de_passe;

    public Client() {}

    public Client(int id, String nom, String prenom, String adresse, String telephone, 
                  String numeroCNI, String photoRecto, String photoVerso, String mot_de_passe) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.telephone = telephone;
        this.numeroCNI = numeroCNI;
        this.photoRecto = photoRecto;
        this.photoVerso = photoVerso;
        this.mot_de_passe = mot_de_passe;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getNumeroCNI() { return numeroCNI; }
    public void setNumeroCNI(String numeroCNI) { this.numeroCNI = numeroCNI; }

    public String getPhotoRecto() { return photoRecto; }
    public void setPhotoRecto(String photoRecto) { this.photoRecto = photoRecto; }

    public String getPhotoVerso() { return photoVerso; }
    public void setPhotoVerso(String photoVerso) { this.photoVerso = photoVerso; }

    public String getmot_de_passe() { return mot_de_passe; }
    public void setmot_de_passe(String mot_de_passe) { this.mot_de_passe = mot_de_passe; }
}
