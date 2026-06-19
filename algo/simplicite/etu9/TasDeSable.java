package iut.sae.algo.simplicite.etu9;

public class TasDeSable {
    public static int[][] effondrer(int[][] bac) {
        if (bac == null || bac.length == 0 || bac[0].length == 0) {
            return bac;
        }

        int lignes = bac.length;
        int colonnes = bac[0].length;
        int[][] grille = new int[lignes][colonnes];
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                grille[i][j] = bac[i][j];
            }
        }

        boolean grilleInstable;
        do {
            grilleInstable = false;
            for (int i = 0; i < lignes; i++) {
                for (int j = 0; j < colonnes; j++) {
                    if (i > 0 && grille[i][j] - grille[i - 1][j] > 1) {
                        grille[i][j]--;
                        grille[i - 1][j]++;
                        grilleInstable = true;
                    }
                    if (j < colonnes - 1 && grille[i][j] - grille[i][j + 1] > 1) {
                        grille[i][j]--;
                        grille[i][j + 1]++;
                        grilleInstable = true;
                    }
                    if (i < lignes - 1 && grille[i][j] - grille[i + 1][j] > 1) {
                        grille[i][j]--;
                        grille[i + 1][j]++;
                        grilleInstable = true;
                    }
                    if (j > 0 && grille[i][j] - grille[i][j - 1] > 1) {
                        grille[i][j]--;
                        grille[i][j - 1]++;
                        grilleInstable = true;
                    }
                }
            }
        } while (grilleInstable);

        return grille;
    }
}
