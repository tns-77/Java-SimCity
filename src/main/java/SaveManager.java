package main.java;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.lang.reflect.Modifier;

import javax.swing.JPanel;

public class SaveManager {

    private static final Gson gson = new GsonBuilder()
        .setExclusionStrategies(new NonSerializableExclusionStrategy())
        .setPrettyPrinting() // Ajout de cette ligne pour activer le formatage lisible
        .create();

    /**
     * Sauvegarde l'état du jeu dans un fichier JSON.
     *
     * @param gameState L'état du jeu à sauvegarder.
     * @param filePath  Le chemin du fichier où sauvegarder.
     */
    public static void saveGame(GameState gameState, String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(gameState, writer);
            System.out.println("Jeu sauvegardé en JSON : " + filePath);
        } catch (IOException e) {
            System.err.println("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }

    /**
     * Charge l'état du jeu à partir d'un fichier JSON.
     *
     * @param filePath Le chemin du fichier à charger.
     * @return L'état du jeu chargé, ou null en cas d'erreur.
     */
    public static GameState loadGame(String filePath) {
        try (FileReader reader = new FileReader(filePath)) {
            GameState gameState = gson.fromJson(reader, GameState.class);
            System.out.println("Jeu chargé depuis JSON : " + filePath);
            return gameState;
        } catch (IOException e) {
            System.err.println("Erreur lors du chargement : " + e.getMessage());
            return null;
        }
    }
}