package model;

/**
 * Représente un article du catalogue de Respawn Arena.
 * Cette classe sert uniquement à transporter les données entre la BDD et l'interface graphique.
 */
public class Article {

    private int id;
    private String libelle;
    private String categorie; // BOISSON, SNACK, PASS_JEU, GOODIES
    private double prixUnitaireHT;
    private double tauxTVA;
    private int stock;
    private int seuilAlerte;
    private int idFournisseur;
    private String nomFournisseur; // Récupéré via jointure SQL pour l'affichage

    // 1. Constructeur complet (utilisé lors de la lecture depuis la base de données)
    public Article(int id, String libelle, String categorie, double prixUnitaireHT,
                   double tauxTVA, int stock, int seuilAlerte, int idFournisseur, String nomFournisseur) {
        this.id = id;
        this.libelle = libelle;
        this.categorie = categorie;
        this.prixUnitaireHT = prixUnitaireHT;
        this.tauxTVA = tauxTVA;
        this.stock = stock;
        this.seuilAlerte = seuilAlerte;
        this.idFournisseur = idFournisseur;
        this.nomFournisseur = nomFournisseur;
    }

    // 2. Constructeur sans ID (utilisé lors de la création d'un nouvel article avant insertion en BDD)
    public Article(String libelle, String categorie, double prixUnitaireHT,
                   double tauxTVA, int stock, int seuilAlerte, int idFournisseur) {
        this(0, libelle, categorie, prixUnitaireHT, tauxTVA, stock, seuilAlerte, idFournisseur, null);
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }

    public double getPrixUnitaireHT() { return prixUnitaireHT; }
    public void setPrixUnitaireHT(double prixUnitaireHT) { this.prixUnitaireHT = prixUnitaireHT; }

    public double getTauxTVA() { return tauxTVA; }
    public void setTauxTVA(double tauxTVA) { this.tauxTVA = tauxTVA; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public int getSeuilAlerte() { return seuilAlerte; }
    public void setSeuilAlerte(int seuilAlerte) { this.seuilAlerte = seuilAlerte; }

    public int getIdFournisseur() { return idFournisseur; }
    public void setIdFournisseur(int idFournisseur) { this.idFournisseur = idFournisseur; }

    public String getNomFournisseur() { return nomFournisseur; }
    public void setNomFournisseur(String nomFournisseur) { this.nomFournisseur = nomFournisseur; }

    // Méthodes métiers utiles pour l'affichage et les calculs
    public boolean estEnAlerteStock() {
        return this.stock <= this.seuilAlerte;
    }

    public double getPrixUnitaireTTC() {
        double ttc = this.prixUnitaireHT * (1 + (this.tauxTVA / 100.0));
        return Math.round(ttc * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return this.libelle + " (" + getPrixUnitaireTTC() + " € TTC)";
    }
}