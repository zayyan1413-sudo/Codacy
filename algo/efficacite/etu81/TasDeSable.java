package iut.sae.algo.efficacite.etu81;

public class TasDeSable {

    public static int[][] effondrer(int[][] bac) {
        if (bac == null || bac.length == 0 || bac[0].length == 0) {
            return bac;
        }

        boolean changed = true;
        // Complexité : O(itérations * ligne * colonne)
        while (changed) {
            changed = false;

            for (int i = 0; i < bac.length; i++) {
                for (int j = 0; j < bac[i].length; j++) {
                    
                    // Complexité : O(1)
                    if (bac[i][j] > 1) {
                        
                        if (i > 0) { 
                            if (bac[i][j] - bac[i - 1][j] > 1) { 
                                bac[i][j]--;
                                bac[i - 1][j]++;
                                changed = true;
                            }
                        }

                        if (j < bac[i].length - 1) { 
                            if (bac[i][j] - bac[i][j + 1] > 1) { 
                                bac[i][j]--;
                                bac[i][j + 1]++;
                                changed = true;
                            }
                        }

                        if (i < bac.length - 1) { 
                            if (bac[i][j] - bac[i + 1][j] > 1) { 
                                bac[i][j]--;
                                bac[i + 1][j]++;
                                changed = true;
                            }
                        }

                        if (j > 0) { 
                            if (bac[i][j] - bac[i][j - 1] > 1) { 
                                bac[i][j]--;
                                bac[i][j - 1]++;
                                changed = true;
                            }
                        }
                    }
                }
            }
        }
        return bac;
    }
   
}
