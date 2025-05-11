package main.java.view;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import main.java.model.Building.*;
import main.java.model.BuildingType;
import main.java.model.BuildingType2;

/**
 * BuildingSelectorDialog :
 * Fenêtre modale affichant une liste verticale de bâtiments à sélectionner.
 * Combine l'affichage d'images (BuildingType) et l'affichage des coûts (BuildingType2).
 * Exclut explicitement les types BUS, SUBWAY et ROAD.
 */
public class BuildingSelectorDialog extends JDialog {
    // Référence à la fenêtre principale du jeu, utilisée pour centrer la boîte de dialogue
    private final Metropolis metropolis;

    /**
     * Constructeur de la boîte de dialogue.
     * @param metropolis Fenêtre parente, pour centrer le JDialog et accéder au GrilleManager.
     */
    public BuildingSelectorDialog(Metropolis metropolis) {
        // Appel du constructeur parent (JDialog) : parent, titre, modalité
        super(metropolis, "Choisissez un bâtiment", true);
        this.metropolis = metropolis;

        // 1. Création du panneau principal en colonne
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        // Ajout d'une marge interne de 10px tout autour
        listPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Compteur pour ajuster dynamiquement la taille du JDialog
        int buildingCount = 0;

        // 2. Boucle sur tous les BuildingType pour construire chaque ligne
        for (BuildingType imgType : BuildingType.values()) {
            // a) Ignorer les types BUS, SUBWAY, ROAD
            if (imgType == BuildingType.SUBWAY ||
                imgType == BuildingType.ROAD ||
                imgType.getImage() == null) {
                continue; // passe au suivant
            }

            // b) Récupérer l'instance correspondante pour les coûts
            BuildingType2 valType = BuildingType2.valueOf(imgType.name());
            Building building = valType.getInstance();

            buildingCount++;
            // c) Créer le panneau ligne pour ce bâtiment
            JPanel itemPanel = createBuildingItem(imgType, building);
            // Ajouter la ligne au panneau principal
            listPanel.add(itemPanel);
            // Ajouter un espace vertical de 5px entre les lignes
            listPanel.add(Box.createVerticalStrut(5));
        }

        // 3. Mettre le panneau principal dans un JScrollPane
        JScrollPane scrollPane = new JScrollPane(
            listPanel,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );
        // Supprimer la bordure par défaut du JScrollPane
        scrollPane.setBorder(null);

        // 4. Configurer le JDialog
        setLayout(new BorderLayout());
        // Placer le scrollPane au centre
        add(scrollPane, BorderLayout.CENTER);
        // Définir la taille : largeur 400px, hauteur adaptée (max 600px)
        setSize(400, Math.min(600, 120 + buildingCount * 100));
        // Centrer par rapport à la fenêtre parente
        setLocationRelativeTo(metropolis);
        // Afficher la boîte (bloquante)
        setVisible(true);
    }

    /**
     * Crée un panneau représentant un bâtiment sans effets de hover.
     * Layout horizontal : [Icône] [Coûts]
     * @param imgType Type utilisé pour l'image (BuildingType)
     * @param building Instance utilisée pour récupérer les coûts
     * @return JPanel configuré avec icône et textes
     */
    private JPanel createBuildingItem(BuildingType imgType, Building building) {
        // Création du panneau conteneur de la ligne
        JPanel item = new JPanel();
        // Disposition horizontale (BoxLayout X_AXIS)
        item.setLayout(new BoxLayout(item, BoxLayout.X_AXIS));
        // Alignement à gauche pour occuper toute la largeur
        item.setAlignmentX(Component.LEFT_ALIGNMENT);
        // Bordure grise + marge interne de 5px
        item.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.GRAY),
            new EmptyBorder(5, 5, 5, 5)
        ));
        // Hauteur fixe 100px, largeur maximale
        item.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        // === PARTIE VISUELLE ===
        // 1. Icône du bâtiment (80x80)
        ImageIcon icon = new ImageIcon(
            imgType.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH)
        );
        JLabel iconLabel = new JLabel(icon);
        // Ajouter un espace de 10px à droite de l'icône
        iconLabel.setBorder(new EmptyBorder(0, 0, 0, 10));
        item.add(iconLabel);

        // 2. Texte des coûts (colonne de deux lignes)
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false); // fond transparent pour laisser voir item
        textPanel.add(new JLabel("     " + building.getClass().getSimpleName() +"     " ));
        textPanel.add(Box.createVerticalStrut(10));
        // Ligne 1 : coût de construction
        textPanel.add(new JLabel("Coût de construction : " + building.getCostBuilding()+ " $"));
        // Petit espace vertical de 5px
        textPanel.add(Box.createVerticalStrut(5));
        // Ligne 2 : coût de maintenance
        textPanel.add(new JLabel("Coût de maintenance : " + building.getCostMaintainingBuilding() + " $"));
        item.add(textPanel);

        // Prend l'espace restant pour pousser les composants vers la gauche
        item.add(Box.createHorizontalGlue());

        // === INTERACTION AU CLIC SEULEMENT ===
        item.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Lors du clic, mise à jour du GrilleManager
                metropolis.getGrilleManager().setCurrentBuildingType(imgType);
                metropolis.getGrilleManager().setSelectedBuilding(imgType);
                dispose(); // fermer le dialogue
                metropolis.getScreen().requestFocus();
            }
        });

        return item;
    }
}


