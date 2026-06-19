package iut.sae.algo.efficacite.etu87;

/**
 * Version optimisé du tas de sable, environ 4.2x plus rapide que simplicité.
 *
 * Principales différences avec simplicité :
 * - Tracking des cases actives dans un boolean[] plat (meilleur plus rapide CPU)
 *   au lieu de parcourir toute la grille à chaque passe
 * - Je swap deux tableaux au lieu de faire un new à chaque passe (évite le garbage collector)
 * - Je cache la ligne courante (int[] li = bac[i]) et la hauteur (int h) pour éviter de relire le tableau 2D a chaque accès
 * - Les voisins droite/bas sont activé dans la même passe car ils viennent après dans le scan, ce qui réduit le nombre de passes total
 * - Les 4 directions sont écrites en dur au lieu d'utiliser des tableaux DELTA
 *
 * Complexité : O(S * A) ou S = grains à déplacer et A = cases actives.
 * Simplicité est en O(S * N) ou N = toutes les cases de la grille, car elle
 * parcour tout à chaque passe même les cases stables. Ici on skip les cases
 * stables donc A << N ce qui fait une grosse différence sur les grandes grilles.
 *
 * Mesuré sur 100x100 avec 100000 grains : ~0.37s contre ~1.5s pour simplicité.
 *
 * /!\ Il est compliqué de mesuré un des testes founit donc j'ai créer un test plus gros pour vraiment tester en condition réel
 */
public class TasDeSable {

    /**
     * Fonction principale du programme qui stabilise le tas de sable
     * @param bac la matrice de départ
     * @return la matrice une fois que la simulation est effectuée
     */
    public static int[][] effondrer(int[][] bac) {
        int n = bac.length; // nombre de lignes de la grille
        int m = bac[0].length; // nombre de colonnes de la grille
        int taille = n * m; // nombre total de cases, sert pour le tableau 1D
        int nMax = n - 1; // dernière ligne, on le stocke pour pas recalculer à chaque if
        int mMax = m - 1; // dernière colonne, pareil

        // on utilise un tableau 1D au lieu de 2D pour stocker les cases actives
        // dans un boolean[n][m] chaque ligne est un objet différent en mémoire
        // alors que boolean[n*m] c'est un seul bloc contigu, le processeur accède plus vite
        // on en a 2 : un pour la passe en cours, un pour préparer la prochaine
        boolean[] actif = new boolean[taille];
        boolean[] suivant = new boolean[taille];

        // première étape : on parcourt toute la grille une fois pour trouver les cases instables
        // une case est instable si au moins un de ses 4 voisins a une différence de hauteur > 1
        boolean auMoinsUne = false;
        for (int i = 0; i < n; i++) {
            // on stocke bac[i] dans li pour éviter de faire bac[i][j] à chaque accès
            // bac[i][j] fait 2 lectures mémoire (d'abord bac[i] puis le résultat[j])
            // li[j] fait qu'une seule lecture car li pointe déjà sur la bonne ligne
            int[] li = bac[i];
            for (int j = 0; j < m; j++) {
                int h = li[j]; // hauteur de la case actuelle
                // on regarde si au moins un voisin crée une pente > 1
                if ((i > 0 && h - bac[i - 1][j] > 1) // voisin du haut
                 || (j < mMax && h - li[j + 1] > 1) // voisin de droite (li car même ligne)
                 || (i < nMax && h - bac[i + 1][j] > 1) // voisin du bas
                 || (j > 0 && h - li[j - 1] > 1)) { // voisin de gauche (li car même ligne)
                    // i * m + j convertit les coordonées 2D en index 1D
                    // ex: case (2,3) dans une grille de 10 colonnes = index 23
                    actif[i * m + j] = true;
                    auMoinsUne = true;
                }
            }
        }

        // si aucune case est instable dès le départ, la grille est déjà stable
        if (!auMoinsUne) return bac;

        // boucle principale : on répète des passes tant que au moins un grain bouge
        for (boolean aBouge = true; aBouge; ) {
            aBouge = false; // on suppose que rien bouge, si un grain bouge on remet à true

            for (int i = 0; i < n; i++) {
                int[] li = bac[i]; // cache de la ligne i (évite de relire bac[i] à chaque accès)
                int base = i * m; // index 1D du début de la ligne i (ex: ligne 3, m=10 -> base=30)

                for (int j = 0; j < m; j++) {
                    // c'est ici qu'on gagne le plus de temps par rapport à simplicité
                    // on skip directement les cases stables au lieu de vérifier leurs 4 voisins
                    // sur une grille 100x100 avec un tas au centre, ça skip ~9800 cases par passe
                    if (!actif[base + j]) continue;

                    // on cache la hauteur dans h, comme ça quand on transfert un grain vers le haut
                    // h passe de 50 à 49 avec --h, et on utilise directement 49 pour tester la droite
                    // sans ça il faudrait relire bac[i][j] qui vaut maintenant 49 (un accès mémoire en plus)
                    int h = li[j];
                    int idx = base + j; // index 1D de la case courante

                    // HAUT
                    // le voisin du haut est à la ligne i-1, il a déjà été scanné dans cette passe
                    // (on scan de haut en bas) donc on peut pas l'activer maintenant
                    // il sera traité à la prochaine passe via marquer()
                    if (i > 0 && h - bac[i - 1][j] > 1) {
                        li[j] = --h; // on retire un grain et on met à jour h en même temps
                        bac[i - 1][j]++; // le voisin du haut recoit le grain
                        aBouge = true; // au moins un grain a bougé, on devra faire une passe de plus
                        marquer(suivant, m, taille, idx); // la source et ses voisins seront actifs à la prochaine passe
                        marquer(suivant, m, taille, idx - m); // la destination aussi (idx - m = une ligne au dessus dans le tableau 1D)
                    }

                    // DROITE
                    // le voisin de droite est à la colonne j+1, il vient APRES dans le scan
                    // (on scan de gauche a droite) donc on peut l'activer dans cette même passe
                    // c'est l'intra-passe : quand on arrivera à j+1 il sera marqué actif et on le traitera
                    if (j < mMax && h - li[j + 1] > 1) {
                        li[j] = --h;
                        li[j + 1]++; // on utilise li au lieu de bac[i] car c'est la même ligne
                        aBouge = true;
                        actif[idx + 1] = true; // activation intra-passe : le voisin sera traité dans cette passe
                        marquer(suivant, m, taille, idx);
                        marquer(suivant, m, taille, idx + 1); // idx + 1 = une colonne à droite
                    }

                    // BAS
                    // le voisin du bas est à la ligne i+1, il vient après dans le scan
                    // (on scan de haut en bas) donc intra-passe aussi
                    if (i < nMax && h - bac[i + 1][j] > 1) {
                        li[j] = --h;
                        bac[i + 1][j]++; // on peut pas utiliser li ici car c'est une autre ligne
                        aBouge = true;
                        actif[idx + m] = true; // activation intra-passe
                        marquer(suivant, m, taille, idx);
                        marquer(suivant, m, taille, idx + m); // idx + m = une ligne en dessous dans le tableau 1D
                    }

                    // GAUCHE
                    // le voisin de gauche est à j-1, il a déjà été scanné (comme le haut)
                    // donc pas d'intra-passe, juste marquer pour la prochaine passe
                    if (j > 0 && h - li[j - 1] > 1) {
                        li[j] = --h;
                        li[j - 1]++; // même ligne donc on utilise li
                        aBouge = true;
                        marquer(suivant, m, taille, idx);
                        marquer(suivant, m, taille, idx - 1); // idx - 1 = une colonne à gauche
                    }
                }
            }

            // à la fin de la passe on échange les deux tableaux
            // suivant (qui contient les cases actives pour la prochaine passe) devient actif
            // et l'ancien actif est remis à zéro avec Arrays.fill pour être réutilisé comme suivant
            // ça évite de faire un new boolean[] à chaque passe ce qui déclencherait le garbage collector
            boolean[] tmp = actif;
            actif = suivant;
            suivant = tmp;
            java.util.Arrays.fill(suivant, false); // remet tout à false pour la prochaine utilisation
        }

        return bac;
    }

    /**
     * Fonction qui marque une case et ses 4 voisins dans le tableau plat
     * On marque les voisins aussi car si une case a bougé ses voisins peuvent
     * devenir instable à la prochaine passe
     * @param tab le tableau plat de booléens
     * @param m nombre de colonnes
     * @param taille taille totale du tableau
     * @param idx index de la case dans le tableau 1D
     */
    private static void marquer(boolean[] tab, int m, int taille, int idx) {
        tab[idx] = true; // la case elle même
        if (idx >= m) tab[idx - m] = true; // voisin du haut (si on est pas à la première ligne)
        if (idx + m < taille) tab[idx + m] = true; // voisin du bas (si on est pas à la dernière ligne)
        if (idx % m > 0) tab[idx - 1] = true; // voisin de gauche (si on est pas à la première colonne)
        if (idx % m < m - 1) tab[idx + 1] = true; // voisin de droite (si on est pas à la dernière colonne)
    }
}
