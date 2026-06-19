package iut.sae.algo.efficacite.etu52;

/**
 * Simule l'effondrement d'un tas de sable, le plus rapidement possible.
 * 
 * Afin de limiter le temps d'exécution, un tableau de booléens servira à marquer les cases à vérifier.
 * 
 * Si une case est "plus haute" que sa voisine de plus que 1, la hauteur se
 * répartira de 1 en 1, jusqu'à stabilité du tas de sable.
 * ex: case 1 : 6 et case 2 : 2 = case 1 : 5 et case 2 : 3, etc...
 */
public class TasDeSable {

    /**
     * Effondre le tas de sable jusqu'à stabilité de la matrice
     * Complexité: soit n le nombre de cases => O(n³)
     * 
     * @param bac matrice représentant le tas de sable initial
     * @return la matrice "stabilisée"
     */
    public static int[][] effondrer(int[][] bac) {
        boolean estStable = false;
        int nbColonnes = bac[0].length;
        int tailleTotale = bac.length * nbColonnes;

        boolean[] instable = new boolean[tailleTotale];

        // Utilisation d'un tableau de booléens pour marquer les cases qui pourraient être instables
        int i = 0;
        for (int x = 0; x < bac.length; x++) {
            for (int y = 0; y < nbColonnes; y++) {
                if (bac[x][y] > 1) {
                    instable[i] = true;
                }
                i++;
            }
        }


        while (!estStable) {
            estStable = true;
            i = 0;

            // On parcourt les cases instables du tableau
            for (int x = 0; x < bac.length; x++) {
                for (int y = 0; y < nbColonnes; y++) {
                    if (instable[i]) {
                        instable[i] = false;

                        if (effondrerCase(bac, x, y, i, nbColonnes, instable)) {
                            estStable = false;
                        }
                    }
                    i++;
                }
            }
        }
        return bac;
    }

    /**
     * Tente d'effondrer la case (x, y) vers un de ses voisins.
     * Complexité: O(1)
     *  
     * @param bac le bac à sable à modifier
     * @param x l'indice de la ligne
     * @param y l'indice de la colonne
     * @return true si un déplacement a eu lieu, false sinon.
     */
    public static boolean effondrerCase(int[][] bac, int x, int y, int i, int nbColonnes, boolean[] instable) {

        boolean deplacement = false;

        // Différence avec le HAUT
        if (x > 0 && bac[x][y] - bac[x - 1][y] > 1) {
            bac[x][y] -= 1;
            bac[x - 1][y] += 1;
            deplacement = true;
        }

        // Différence avec la DROITE
        if (y < nbColonnes - 1 && bac[x][y] - bac[x][y + 1] > 1) {
            bac[x][y] -= 1;
            bac[x][y + 1] += 1;
            deplacement = true;
        }

        // Différence avec le BAS
        if (x < bac.length - 1 && bac[x][y] - bac[x + 1][y] > 1) {
            bac[x][y] -= 1;
            bac[x + 1][y] += 1;
            deplacement = true;
        }

        // Différence avec la GAUCHE
        if (y > 0 && bac[x][y] - bac[x][y - 1] > 1) {
            bac[x][y] -= 1;
            bac[x][y - 1] += 1;
            deplacement = true;
        }

        // Si un déplacement a eu lieu : marque toutes les cases adjacentes à la case qui s'est effondrée comme instables
        if (deplacement) {
            instable[i] = true;
            if (x > 0)
                instable[i - nbColonnes] = true;
            if (y < nbColonnes - 1)
                instable[i + 1] = true;
            if (x < bac.length - 1)
                instable[i + nbColonnes] = true;
            if (y > 0)
                instable[i - 1] = true;
        }

        return deplacement;
    }
}
