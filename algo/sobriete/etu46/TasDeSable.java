package iut.sae.algo.sobriete.etu46;

public class TasDeSable {
    public static int[][] effondrer(int bac[][]) {
        int hauteur = bac.length; // on les calcule ici pour éviter de les réutiliser a chaque fois pour utiliser moins de ressource
        int largeur = bac[0].length; // on les calcule ici pour éviter de les réutiliser a chaque fois pour utiliser moins de ressource

        boolean tasInstable= true;

        while ( tasInstable ){
            tasInstable = false;

            for ( int y = 0; y < hauteur; y++){
                for ( int x = 0; x < largeur; x++){
                    boolean doitSEffondrer = false;

                    if (y > 0 && bac[y][x] - bac[y-1][x] > 1) doitSEffondrer = true;
                    else if (x < largeur - 1 && bac[y][x] - bac[y][x+1] > 1) doitSEffondrer = true;
                    else if (y < hauteur - 1 && bac[y][x] - bac[y+1][x] > 1) doitSEffondrer = true;
                    else if (x > 0 && bac[y][x] - bac[y][x-1] > 1) doitSEffondrer = true;

                    if(doitSEffondrer){
                        tasInstable = true;

                        if (y > 0 && bac[y][x] - bac[y-1][x] > 1){  // Si le résultat de la case du milieu moins celle de la case au dessus est strictement supérieur à 1
                            bac[y][x] -= 1; // On retire 1 de la case du milieu
                            bac[y-1][x] += 1; // On ajoute 1 à la case du dessus
                        }
                        
                        if (x < largeur - 1 && bac[y][x] - bac[y][x+1] > 1){ // Si le résultat de la case du milieu moins celle de la case à droite est strictement supérieur à 1
                            bac[y][x] -= 1; // On retire 1 de la case du milieu
                            bac[y][x+1] += 1; // On ajoute 1 à la case à droite
                        }
                        
                        if (y < hauteur - 1 && bac[y][x] - bac[y+1][x] > 1){ // Si le résultat de la case du milieu moins celle de la case en dessous est strictement supérieur à 1
                            bac[y][x] -= 1; // On retire 1 de la case du milieu
                            bac[y+1][x] += 1; // On ajoute 1 à la case en dessous
                        }
                        
                        if (x > 0 && bac[y][x] - bac[y][x-1] > 1){ // Si le résultat de la case du milieu moins celle de la case à gauche est strictement supérieur à 1
                            bac[y][x] -= 1; // On retire 1 de la case du milieu
                            bac[y][x-1] += 1; // On ajoute 1 à la case à gauche              
                        }


                    }

                }
            }
        }
        return bac;
    }
}
