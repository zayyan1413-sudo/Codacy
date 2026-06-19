package iut.sae.algo.simplicite.etu72;

public class TasDeSable {
    // Fait s'effondrer le sable jusqu'à ce que la grille soit stable
    public static int[][] effondrer(int bac[][]) {
        // Boucle tant que ça bouge encore
        boolean instable = true;

        while (instable) {
            instable = false;
            // On parcourt toutes les cases de la grille
            for(int i =0;i<bac.length;i++){
                for(int j=0; j<bac[i].length;j++){
                    // 1. Voisin du HAUT
                    // Si écart de + de 1 grain : on donne 1 grain au haut
                    if(i>0 && bac[i][j]-bac[i-1][j]>1){
                        bac[i][j]=bac[i][j]-1;
                        bac[i-1][j]=bac[i-1][j]+1;
                        instable=true;// Ça a bougé
                    }
                    // 2. Voisin de DROITE
                    // Si écart de + de 1 grain : on donne 1 grain à droite
                    if(j<bac[i].length -1 && bac[i][j]-bac[i][j+1]>1){
                        bac[i][j]=bac[i][j]-1;
                        bac[i][j+1]=bac[i][j+1]+1;
                        instable=true;
                    }
                    // 3. Voisin du BAS
                    // Si écart de + de 1 grain : on donne 1 grain au bas
                    if(i<bac.length -1 && bac[i][j]-bac[i+1][j]>1){
                        bac[i][j]=bac[i][j]-1;
                        bac[i+1][j]=bac[i+1][j]+1;
                        instable=true;
                    }
                    // 4. Voisin de GAUCHE
                    // Si écart de + de 1 grain : on donne 1 grain à gauche
                    if(j>0 && bac[i][j]-bac[i][j-1]>1){
                        bac[i][j]=bac[i][j]-1;
                        bac[i][j-1]=bac[i][j-1]+1;
                        instable=true;
                    }
                }
            }
            
        }
        // Renvoie la grille finale une fois stabilisée
        return bac;
    }
}
