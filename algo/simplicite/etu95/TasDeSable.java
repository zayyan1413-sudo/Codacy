package iut.sae.algo.simplicite.etu95;

import java.util.Arrays;

public class TasDeSable {
    
    /**
     * Effondre un tas de sable jusqu'à ce qu'il soit stable
     * @param bac La grille de sable initiale
     * @return La grille stable après effondrement
     */
    public static int[][] effondrer(int[][] bac) {
        if (bac == null || bac.length == 0 || bac[0].length == 0) {
            return bac;
        }
        
        int hauteur = bac.length;
        int largeur = bac[0].length;
        
        // Copie profonde de la grille
        int[][] grille = new int[hauteur][largeur];
        for (int i = 0; i < hauteur; i++) {
            grille[i] = Arrays.copyOf(bac[i], largeur);
        }
        
        boolean stable = false;
        
        while (!stable) {
            stable = true;
            
            // Parcourir toutes les cellules
            for (int i = 0; i < hauteur; i++) {
                for (int j = 0; j < largeur; j++) {
                    if (grille[i][j] >= 4) {
                        stable = false;
                        int grains = grille[i][j];
                        grille[i][j] = grains % 4;
                        int nbTombes = grains / 4;
                        
                        // Distribuer aux voisins
                        if (i > 0) grille[i-1][j] += nbTombes;
                        if (i < hauteur-1) grille[i+1][j] += nbTombes;
                        if (j > 0) grille[i][j-1] += nbTombes;
                        if (j < largeur-1) grille[i][j+1] += nbTombes;
                    }
                }
            }
        }
        
        return grille;
    }
}
