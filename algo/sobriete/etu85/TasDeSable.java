package iut.sae.algo.sobriete.etu85;

public class TasDeSable {

    /**
     * Fait s'effondrer le bac de sable jusqu'à ce qu'il soit stable.
     * Fusionne estInstable et effondrerCase en une seule fonction pour
     * éviter de parcourir les voisins deux fois.
     *
     * @param bac le tableau 2D représentant le bac de sable
     * @return le bac de sable stable
     */
    public static int[][] effondrer(int bac[][]) {
        // On répète tant qu'une case a changé lors du dernier passage
        while(true){
        boolean modif = false ;
        //Parcours de toites les case une par une 
        for (int i = 0 ; i < bac.length ; i++){
            for (int j = 0 ; j < bac[0].length ; j++){
                // Si case modif , modif = true
                if(effondrerCase(bac, i, j)){
                    modif = true; 
                }
            }

        }
        // si aucune case n'a changer le bac est stable : break
        if (!modif){
            break;
        }
    }
        return bac;
    }


    
    /**
     * Effectue l'effondrement d'une case vers ses voisins.
     * Vérifie et effectue l'effondrement en un seul parcours des voisins,
     * ce qui évite de les parcourir deux fois (pas de estInstable séparé).
     * Les voisins sont parcourus dans l'ordre horaire : haut, droite, bas, gauche.
     *
     * @param bac le tableau 2D représentant le bac de sable
     * @param ligne ligne de la case à effondrer
     * @param colonne colonne de la case à effondrer
     * @return true si au moins un grain a été transféré, false sinon
     */
    public static boolean effondrerCase(int bac[][], int ligne, int colonne) {
        int nbLignes = bac.length;
        int nbColones = bac[0].length;
        boolean changer = false ;

        // Voisins dans l'ordre horaire : haut, droite, bas, gauche
        int[] voisinHaut = { ligne - 1, colonne };
        int[] voisinDroite = { ligne, colonne + 1 };
        int[] voisinBas = { ligne + 1, colonne };
        int[] voisinGauche = { ligne, colonne - 1 };

        int[][] voisins = { voisinHaut, voisinDroite, voisinBas, voisinGauche };

        for (int i = 0; i < voisins.length; i++) {
            int vLigne = voisins[i][0];
            int vColonne = voisins[i][1];

            if (estDansTab(vLigne, vColonne, nbLignes, nbColones)) {
                if (bac[ligne][colonne] - bac[vLigne][vColonne] > 1) {

                    // Ajoute un grain au voisin
                    bac[vLigne][vColonne] = bac[vLigne][vColonne] + 1;

                    // Retire un grain à la case centrale
                    bac[ligne][colonne] = bac[ligne][colonne] - 1;
                    changer = true ;
                }
            }
        }
        return changer ;
    }


    /**
     * Vérifie si une position appartient bien au tableau.
     * Permet d'éviter de sortir des limites lors de l'accès aux voisins.
     *
     * @param ligne numéro de ligne à vérifier
     * @param colone numéro de colonne à vérifier
     * @param nbLigne nombre total de lignes
     * @param nbColonnes nombre total de colonnes
     * @return true si la position est valide, false sinon
     */
    public static boolean estDansTab(int ligne, int colone, int nbLigne, int nbColonnes) {
        // verifie que la ligne est dans le bac
        if (ligne < 0 || ligne >= nbLigne) {
            return false;
        }
        // verifie que la colonne est dans le bac
        if (colone < 0 || colone >= nbColonnes) {
            return false;
        }
        return true;
    }
}
