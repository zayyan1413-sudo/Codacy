package iut.sae.algo.sobriete.etu48;

public class TasDeSable {
    /**
     * Simule l'effondrement d'un tas de sable jusqu'à sa stabilisation.
     * Cette version privilégie la sobriété : aucune structure de données
     * additionnelle n'est créée (pas de tableau en plus).
     * Les modifications sont faites directement sur le bac.
     *
     * @param bac la grille des grains de sable, modifiée en place
     * @return le bac stabilisé
     */
    public static int[][] effondrer(int bac[][]) {
        if (bac.length == 0 || bac[0].length == 0) {
            return bac;
        }
        boolean effondrement = true;
        while (effondrement) {
            effondrement = false;
            for (int i = 0; i < bac.length; i++) {
                for (int j = 0; j < bac[i].length; j++) {
                    if (i > 0 && bac[i][j] - bac[i - 1][j] >= 2) {
                        bac[i - 1][j]++;
                        bac[i][j]--;
                        effondrement = true;
                    }
                    if (j < bac[i].length - 1 && bac[i][j] - bac[i][j + 1] >= 2) {
                        bac[i][j + 1]++;
                        bac[i][j]--;
                        effondrement = true;
                    }
                    if (i < bac.length - 1 && bac[i][j] - bac[i + 1][j] >= 2) {
                        bac[i + 1][j]++;
                        bac[i][j]--;
                        effondrement = true;
                    }
                    if (j > 0 && bac[i][j] - bac[i][j - 1] >= 2) {
                        bac[i][j - 1]++;
                        bac[i][j]--;
                        effondrement = true;
                    }
                }
            }
        }
        return bac;
    }
}
