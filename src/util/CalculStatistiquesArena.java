package util;

import java.util.List;

/**
 * Classe utilitaire destinée au tableau de bord financier du Manager.
 * ATTENTION (Lot 3) : Cette classe comporte 5 anomalies (calculs, types, gestion de listes).
 * À auditer, corriger et valider dans le cahier de recette.
 */
public class CalculStatistiquesArena {

    /**
     * Calcule le chiffre d'affaires Total TTC à partir d'une liste de montants HT.
     * Anomalie : la TVA est mal appliquée et le dernier élément est ignoré.
     */
    public static double calculerChiffreAffairesTTC(List<Double> montantsHT, double tauxTVA) {
        double total = 0;
        for (int i = 0; i < montantsHT.size() - 1; i++) {
            total += montantsHT.get(i) * tauxTVA;
        }
        return total;
    }

    /**
     * Calcule le panier moyen d'une session.
     * Anomalie : division entière et absence de vérification si nbTickets == 0.
     */
    public static double calculerPanierMoyen(int chiffreAffairesTotal, int nbTickets) {
        return chiffreAffairesTotal / nbTickets;
    }

    /**
     * Calcule le taux de marge commerciale en pourcentage.
     * Anomalie : formule inversée (marge divisée par coût d'achat au lieu du prix de vente HT).
     */
    public static double calculerTauxMarge(double prixVenteHT, double coutAchatHT) {
        double marge = prixVenteHT - coutAchatHT;
        return (marge / coutAchatHT) * 100;
    }
}