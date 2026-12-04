package dao;

import model.Article;
import util.ConnexionBDD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsable de toutes les opérations SQL sur la table 'article'.
 * Règle d'or : Aucune requête SQL ne doit être écrite dans les fenêtres graphiques (package 'view').
 */
public class ArticleDAO {

    /**
     * READ : Récupère la liste complète des articles avec le nom de leur fournisseur.
     */
    public List<Article> listerTous() {
        List<Article> liste = new ArrayList<>();
        String sql = "SELECT a.id, a.libelle, a.categorie, a.prix_unitaire_ht, a.taux_tva, " +
                     "a.stock, a.seuil_alerte, a.id_fournisseur, f.nom_societe " +
                     "FROM article a " +
                     "JOIN fournisseur f ON a.id_fournisseur = f.id " +
                     "ORDER BY a.libelle ASC";

        try (PreparedStatement pstmt = ConnexionBDD.getConnexion().prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                liste.add(construireArticleDepuisResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur SQL (listerTous) : " + e.getMessage());
        }
        return liste;
    }

    /**
     * READ (Filtre) : Recherche des articles par mot-clé dans le libellé.
     */
    public List<Article> rechercherParLibelle(String motCle) {
        List<Article> liste = new ArrayList<>();
        String sql = "SELECT a.id, a.libelle, a.categorie, a.prix_unitaire_ht, a.taux_tva, " +
                     "a.stock, a.seuil_alerte, a.id_fournisseur, f.nom_societe " +
                     "FROM article a " +
                     "JOIN fournisseur f ON a.id_fournisseur = f.id " +
                     "WHERE a.libelle LIKE ? " +
                     "ORDER BY a.libelle ASC";

        try (PreparedStatement pstmt = ConnexionBDD.getConnexion().prepareStatement(sql)) {
            pstmt.setString(1, "%" + motCle + "%");

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    liste.add(construireArticleDepuisResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erreur SQL (rechercherParLibelle) : " + e.getMessage());
        }
        return liste;
    }

    /**
     * CREATE : Ajoute un nouvel article en base de données.
     */
    public boolean ajouter(Article article) {
        String sql = "INSERT INTO article (libelle, categorie, prix_unitaire_ht, taux_tva, stock, seuil_alerte, id_fournisseur) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = ConnexionBDD.getConnexion().prepareStatement(sql)) {
            pstmt.setString(1, article.getLibelle());
            pstmt.setString(2, article.getCategorie());
            pstmt.setDouble(3, article.getPrixUnitaireHT());
            pstmt.setDouble(4, article.getTauxTVA());
            pstmt.setInt(5, article.getStock());
            pstmt.setInt(6, article.getSeuilAlerte());
            pstmt.setInt(7, article.getIdFournisseur());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur SQL (ajouter) : " + e.getMessage());
            return false;
        }
    }

    /**
     * UPDATE : Met à jour les informations d'un article existant.
     */
    public boolean modifier(Article article) {
        String sql = "UPDATE article SET libelle = ?, categorie = ?, prix_unitaire_ht = ?, " +
                     "taux_tva = ?, stock = ?, seuil_alerte = ?, id_fournisseur = ? " +
                     "WHERE id = ?";

        try (PreparedStatement pstmt = ConnexionBDD.getConnexion().prepareStatement(sql)) {
            pstmt.setString(1, article.getLibelle());
            pstmt.setString(2, article.getCategorie());
            pstmt.setDouble(3, article.getPrixUnitaireHT());
            pstmt.setDouble(4, article.getTauxTVA());
            pstmt.setInt(5, article.getStock());
            pstmt.setInt(6, article.getSeuilAlerte());
            pstmt.setInt(7, article.getIdFournisseur());
            pstmt.setInt(8, article.getId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur SQL (modifier) : " + e.getMessage());
            return false;
        }
    }

    /**
     * DELETE : Supprime un article à partir de son identifiant.
     * Retourne false si l'article est déjà lié à une vente (contrainte de clé étrangère).
     */
    public boolean supprimer(int idArticle) {
        String sql = "DELETE FROM article WHERE id = ?";

        try (PreparedStatement pstmt = ConnexionBDD.getConnexion().prepareStatement(sql)) {
            pstmt.setInt(1, idArticle);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erreur SQL (supprimer) : " + e.getMessage());
            return false;
        }
    }

    /**
     * Méthode privée factorisant la création d'un objet Article à partir d'une ligne SQL.
     */
    private Article construireArticleDepuisResultSet(ResultSet rs) throws SQLException {
        return new Article(
            rs.getInt("id"),
            rs.getString("libelle"),
            rs.getString("categorie"),
            rs.getDouble("prix_unitaire_ht"),
            rs.getDouble("taux_tva"),
            rs.getInt("stock"),
            rs.getInt("seuil_alerte"),
            rs.getInt("id_fournisseur"),
            rs.getString("nom_societe")
        );
    }
}