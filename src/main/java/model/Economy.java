/**
 * Classe gérant l'économie de la ville, incluant le budget,
 * les gains, les dépenses et les remboursements en cas de suppression de bâtiments.
 */
package main.java.model;

public class Economy {

    /**
     * Budget actuel de la ville.
     */
    private  long  budget;

    /**
     * Constructeur initialisant le budget de la ville.
     *
     * @param initialBudget Le budget initial.
     */
    public Economy(int initialBudget) {
        this.budget = initialBudget;
    }

    /**
     * Retourne le budget actuel.
     *
     * @return Le budget disponible.
     */
    public long  getBudget() {
        return this.budget;
    }

    /**
     * Vérifie si une dépense peut être effectuée.
     *
     * @param cost Coût de l'action.
     * @return true si le budget est suffisant, false sinon.
     */
    public boolean canAfford(int cost) {
        return budget >= cost;
    }

    /**
     * Ajoute une somme au budget (gain d'argent).
     *
     * @param amount Le montant à ajouter.
     */
    public void earn(int amount) {
        if (amount > 0) {
            budget += amount;
        }
    }

    /**
     * Dépense une somme du budget si les fonds sont suffisants.
     *
     * @param amount Le montant à dépenser.
     */
    public void spend(int amount) {
        if (canAfford(amount)) {
            budget -= amount;
        }
    }

    /**
     * Calcule le remboursement lorsqu'un bâtiment est supprimé.
     *
     * @param tile La case concernée
     * @return Le montant remboursé (50% du coût de construction).
     */
    public int calculateRefund(Case cell) {
        final double PERCENTAGE = 0.5;
        BuildingType tmp = cell.getBuildingType();   // Coût de construction
        return (int) (GameConfig.tileCost.get(tmp) * PERCENTAGE); // Remboursement de la moitié
    }


    public void setBudget(long money){
        this.budget = money ; 
    }
}
