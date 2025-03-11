/**
 * Classe pour gérer la fiscalité de la ville.
 * Cette classe permet de gérer le taux d'imposition de la ville en fonction de la satisfaction des habitants
 * et de calculer les revenus fiscaux basés sur la population et le taux d'imposition.
 */
package main.java.model;

public class TaxManager {

    /**
     * Le taux d'imposition de la ville.
     */
    private int taxRate;

    /**
     * Constructeur pour initialiser le taux d'imposition.
     *
     * @param taxRate Le taux d'imposition initial.
     */
    public TaxManager(int taxRate) {
        this.taxRate = taxRate;
    }

    /**
     * Ajuste le taux d'imposition en fonction du niveau de satisfaction des
     * habitants. Si la satisfaction est inférieure à 50, le taux est réduit de
     * 10. Si la satisfaction est entre 50 et 80, le taux est réduit de 5. Si la
     * satisfaction est supérieure ou égale à 80, le taux est augmenté de 10. Le
     * taux d'imposition est ensuite limité entre 1 et 100.
     */
    public void adjustTaxRate() {
        int satisfaction = SatisfactionManager.getSatisfaction();
        if (satisfaction < 50) {
            taxRate -= 10;
        } else if (satisfaction < 80) {
            taxRate -= 5;
        } else {
            taxRate += 10;
        }
        taxRate = Math.min(100, Math.max(1, taxRate));
    }

    /**
     * Calcule les revenus fiscaux de la ville en fonction de la population et
     * du taux d'imposition.
     *
     * @param population La population de la ville.
     * @return Le montant des revenus fiscaux.
     */
    public int calculateTaxIncome(int population) {
        return population * taxRate;
    }

    /**
     * Récupère le taux d'imposition actuel de la ville.
     *
     * @return Le taux d'imposition.
     */
    public int getTaxRate() {
        return this.taxRate;
    }

    /**
     * Définit le taux d'imposition de la ville.
     *
     * @param taxRate Le nouveau taux d'imposition.
     */
    public void setTaxRate(int taxRate) {
        this.taxRate = taxRate;
    }
}
