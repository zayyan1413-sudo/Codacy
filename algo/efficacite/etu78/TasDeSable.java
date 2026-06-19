package iut.sae.algo.efficacite.etu78;

/**
 * Classe gérant la simulation de l'effondrement d'un tas de sable
 * Cette implémentation privilégie l'efficacité du code
 */
public class TasDeSable {

    /**
    * Simule l'effondrement d'un tas de sable de manière optimisée
    * Cette version utilise un tableau de booléens pour mémoriser les lignes actives
    * et ignorer les lignes stables, réduisant le temps d'exécution
    * Complexité d'une itération de la boucle while : O(n^2) (où n est la taille du paramètre bac)
    * Complexité totale : O(k × n^2)
    * où k représente le nombre d'itérations nécessaires à la stabilisation du tas de sable (while) et
    * n représente la taille du côté de bac
    *
    * Justification : à chaque itération du while, l'algorithme parcourt au maximum
    * l'ensemble des n^2 cases du tableau grâce aux deux boucles imbriquées.
    * Comme ce parcours est répété jusqu'à ce qu'aucune modification ne soit effectuée,
    * le coût total est O(k × n^2).
    *
    * @param bac Le tableau à deux dimensions représentant le tas de sable initial
    * @return Le tableau à deux dimensions représentant le tas de sable stabilisé
    * 
    */
    public static int[][] effondrer(int bac[][]) {
        
        boolean ligneActives[] = new boolean[bac.length];
        for(int i = 0; i < ligneActives.length;i++){
            ligneActives[i] = true;
        }

        boolean estModifier = true;

        while (estModifier){
            estModifier = false;

            for(int i = 0; i < bac.length; i++){
                if(!ligneActives[i]){
                        continue;  // Saut des lignes inactives
                    }

                boolean ligneModifie = false;
                for(int j = 0; j < bac[i].length; j++){

                    if( i > 0 && (bac[i][j] - bac[i-1][j]) >= 2){ // Haut
                        ajoutHaut(bac, i, j);
                        estModifier = true;
                        ligneActives[i-1] = true;
                        ligneModifie = true;
                    }

                     if(j+1< bac[i].length && (bac[i][j] - bac[i][j+1]) >= 2){ // Droite
                         //Complexité : O(1) (Temps constant)
                         ajoutDroite(bac, i, j);
                         estModifier = true;
                         ligneModifie = true;
                    }

                     if(i+1 < bac.length && (bac[i][j] - bac[i+1][j]) >= 2){ // Bas

                         //Complexité : O(1) (Temps constant)
                         ajoutBas(bac, i, j);
                         estModifier = true;
                         ligneActives[i+1] = true;
                         ligneModifie = true;
                    }

                     if(j > 0 && (bac[i][j] - bac[i][j-1]) >= 2){ // Gauche
                         //Complexité : O(1) (Temps constant)
                         ajoutGauche(bac, i, j);
                        estModifier = true;
                        ligneModifie = true;
                    }
                    
                }
                ligneActives[i] = ligneModifie;
            }
            
        }

        return bac;
    }

    public static void ajoutHaut(int [][]bac, int i, int j){

        bac[i][j]--;
        bac[i-1][j]++;
    }

    public static void ajoutBas(int [][]bac, int i, int j){
        bac[i][j]--;
        bac[i+1][j]++;
    }
    public static void ajoutGauche(int [][]bac, int i, int j){
        bac[i][j]--;
        bac[i][j-1]++;
    }

    public static void ajoutDroite(int [][]bac, int i, int j){
        bac[i][j]--;
        bac[i][j+1]++;
    }

}
