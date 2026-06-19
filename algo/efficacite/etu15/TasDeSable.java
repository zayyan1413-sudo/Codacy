package iut.sae.algo.efficacite.etu15;

public class TasDeSable {

    /**
    * Si la matrice est cérrée alors la compléxité est O(n**2) sinon O(nm)
    * où n est le nombre de lignes et m le nombre de colonnes
    */
    public static int[][] effondrer(int bac[][]) {
        boolean changement = true;
        while (changement) {
            changement = false;
            for (int indiceVertical = 0; indiceVertical < bac.length; indiceVertical++) {
                for (int indiceHorizontale = 0; indiceHorizontale < bac[indiceVertical].length; indiceHorizontale++) {
                    if (bac.length - 1 == 0 && bac[0].length - 1 == 0) {
                        break;
                    }
                    if (bac[indiceVertical][indiceHorizontale] <= 1) {
                        continue;
                    }
                    ;
                    // on évite les coins, traitement plus tard
                    if (indiceVertical != 0 && indiceVertical != bac.length - 1) { // non présents sur les bords du dessus et du dessous
                        // tout ce qui se trouve strictement dans la matrice
                        if (indiceHorizontale != 0 && indiceHorizontale != bac[0].length - 1) { // non présents sur les bords des côtés

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical - 1][indiceHorizontale] > 1) {
                                bac[indiceVertical - 1][indiceHorizontale] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical][indiceHorizontale + 1] > 1) {
                                bac[indiceVertical][indiceHorizontale + 1] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical + 1][indiceHorizontale] > 1) {
                                bac[indiceVertical + 1][indiceHorizontale] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical][indiceHorizontale - 1] > 1) {
                                bac[indiceVertical][indiceHorizontale - 1] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }

                        } else if (indiceHorizontale == 0) { // présents sur le côté gauche

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical - 1][indiceHorizontale] > 1) {
                                bac[indiceVertical - 1][indiceHorizontale] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical][indiceHorizontale + 1] > 1) {
                                bac[indiceVertical][indiceHorizontale + 1] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical + 1][indiceHorizontale] > 1) {
                                bac[indiceVertical + 1][indiceHorizontale] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }

                        } else if (indiceHorizontale == bac[0].length - 1) { // présents sur le côté droit
                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical - 1][indiceHorizontale] > 1) {
                                bac[indiceVertical - 1][indiceHorizontale] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical + 1][indiceHorizontale] > 1) {
                                bac[indiceVertical + 1][indiceHorizontale] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical][indiceHorizontale - 1] > 1) {
                                bac[indiceVertical][indiceHorizontale - 1] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }
                        }

                    } else if (indiceVertical == 0) { // présents sur le haut
                        if (indiceHorizontale != 0 && indiceHorizontale != bac[0].length - 1) { // on évite les coins

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical][indiceHorizontale + 1] > 1) {
                                bac[indiceVertical][indiceHorizontale + 1] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical + 1][indiceHorizontale] > 1) {
                                bac[indiceVertical + 1][indiceHorizontale] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical][indiceHorizontale - 1] > 1) {
                                bac[indiceVertical][indiceHorizontale - 1] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }
                        }
                    } else if (indiceVertical == bac.length - 1) { // présents sur le bas
                        if (indiceHorizontale != 0 && indiceHorizontale != bac[0].length - 1) {
                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical - 1][indiceHorizontale] > 1) {
                                bac[indiceVertical - 1][indiceHorizontale] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical][indiceHorizontale + 1] > 1) {
                                bac[indiceVertical][indiceHorizontale + 1] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }

                            if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical][indiceHorizontale - 1] > 1) {
                                bac[indiceVertical][indiceHorizontale - 1] += 1;
                                bac[indiceVertical][indiceHorizontale] -= 1;
                                changement = true;
                            }
                        }
                    }

                    if (indiceHorizontale == 0 && indiceVertical == 0) { //coin haut gauche
                        if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical][indiceHorizontale + 1] > 1) {
                            bac[indiceVertical][indiceHorizontale + 1] += 1;
                            bac[indiceVertical][indiceHorizontale] -= 1;
                            changement = true;
                        }

                        if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical + 1][indiceHorizontale] > 1) {
                            bac[indiceVertical + 1][indiceHorizontale] += 1;
                            bac[indiceVertical][indiceHorizontale] -= 1;
                            changement = true;
                        }
                    }

                    if (indiceHorizontale == bac[0].length - 1 && indiceVertical == 0) { //coin haut droit
                        if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical + 1][indiceHorizontale] > 1) {
                            bac[indiceVertical + 1][indiceHorizontale] += 1;
                            bac[indiceVertical][indiceHorizontale] -= 1;
                            changement = true;

                        }

                        if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical][indiceHorizontale - 1] > 1) {
                            bac[indiceVertical][indiceHorizontale - 1] += 1;
                            bac[indiceVertical][indiceHorizontale] -= 1;
                            changement = true;
                        }
                    }

                    if (indiceHorizontale == 0 && indiceVertical == bac.length - 1) { //coin bas gauche
                        if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical - 1][indiceHorizontale] > 1) {
                            bac[indiceVertical - 1][indiceHorizontale] += 1;
                            bac[indiceVertical][indiceHorizontale] -= 1;
                            changement = true;
                        }
                        if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical][indiceHorizontale + 1] > 1) {
                            bac[indiceVertical][indiceHorizontale + 1] += 1;
                            bac[indiceVertical][indiceHorizontale] -= 1;
                            changement = true;
                        }
                    }

                    if (indiceHorizontale == bac[0].length - 1 && indiceVertical == bac.length - 1) { //coin bas droit
                        if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical - 1][indiceHorizontale] > 1) {
                            bac[indiceVertical - 1][indiceHorizontale] += 1;
                            bac[indiceVertical][indiceHorizontale] -= 1;
                            changement = true;
                        }

                        if (bac[indiceVertical][indiceHorizontale] - bac[indiceVertical][indiceHorizontale - 1] > 1) {
                            bac[indiceVertical][indiceHorizontale - 1] += 1;
                            bac[indiceVertical][indiceHorizontale] -= 1;
                            changement = true;
                        }
                    }
                }
            }
        }
        return bac;
    }
}
