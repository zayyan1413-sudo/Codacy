package iut.sae.algo.simplicite.etu40;

public class TasDeSable {

    public static int[][] effondrer(int bac[][]) {
        // Tant que seStabilise ne renvoie pas un False donc aucun changemment la boucle continuera.
        while (seStabilise(bac)) {
        }
        return bac;
    }


    public static boolean seStabilise(int bac[][]) {
        boolean estInstable = false;

        // Une double boucle qui parcours tout le bac de sable pour vérifier ou les case sont instable.
        for (int lignes = 0 ; lignes < bac.length ; lignes ++) {
            for (int colonnes = 0; colonnes < bac[lignes].length ; colonnes ++) {

                // Vérifie si la case du dessu est stable ou non (Haut).
                if (lignes > 0 && bac[lignes][colonnes] - bac[lignes-1][colonnes] >= 2) {
                    // Décrémente la case principal
                    bac[lignes][colonnes] -- ;
                    // Incrémente la case adjacente
                    bac[lignes-1][colonnes] ++ ;
                    estInstable = true;
                }

                // Vérifie si la case de droite est stable ou non (Droite).
                if (colonnes + 1 < bac[lignes].length && bac[lignes][colonnes] - bac[lignes][colonnes+1] >= 2) {
                    bac[lignes][colonnes] --;
                    bac[lignes][colonnes+1] ++;
                    estInstable = true;
                }

                // Vérifie si la case du dessou est stable ou non (Bas).
                if (lignes + 1 < bac.length && bac[lignes][colonnes] - bac[lignes+1][colonnes] >= 2) {
                    bac[lignes][colonnes] --;
                    bac[lignes+1][colonnes] ++;
                    estInstable = true;
                }

                // Vérifie si la case de gauche est stable ou non (Gauche).
                if (colonnes > 0 && bac[lignes][colonnes] - bac[lignes][colonnes-1] >= 2) {
                    bac[lignes][colonnes] --;
                    bac[lignes][colonnes-1] ++;
                    estInstable = true;
                }

            }
        }

        return estInstable ;
    }
}
