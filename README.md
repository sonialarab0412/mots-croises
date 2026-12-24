# Solveur de mots croisés

Un programme Java qui remplit une grille de mots croisés tout seul, à partir d'un dictionnaire de 323 422 mots français.

![Une grille de 124 mots remplie par le programme](images/grille.svg)

Cette grille contient 124 mots qui se croisent. Le programme la remplit en 2 secondes environ, en n'explorant que 36 grilles.

## Comment ça marche

La grille est vue comme un **problème de satisfaction de contraintes** :

- chaque emplacement est une variable, et son domaine est la liste des mots encore possibles ;
- à chaque croisement, les deux mots doivent avoir la même lettre ;
- dès qu'une lettre devient impossible d'un côté, on retire les mots concernés de l'autre côté, et ainsi de suite jusqu'à ce que plus rien ne change ;
- quand il n'y a plus rien à déduire, on essaie un mot, et on revient en arrière si la grille est bloquée.

La troisième étape fait presque tout le travail : elle élimine les mauvais mots avant même de les essayer.

| Paquet | Rôle |
| --- | --- |
| `pobj.motx.mots` | le dictionnaire, les filtres par longueur et par lettre |
| `pobj.motx.grille` | la grille, les emplacements, les mots possibles |
| `pobj.motx.csp` | les croisements et le lien avec le solveur |
| `pobj.csp` | le solveur, indépendant des mots croisés |

## Lancer le projet

Il faut Java 11 ou plus.

```bash
javac -encoding UTF-8 -d bin $(find src -name "*.java")
java -cp bin pobj.motx.Main data/reverse.grl premiere
```

Le dernier mot choisit l'ordre de remplissage : `premiere` prend les emplacements dans l'ordre, `min` prend celui qui a le moins de mots possibles.

| Grille | Mots | `premiere` | `min` |
| --- | --- | --- | --- |
| `medium` | 6 | 0,1 s | 0,1 s |
| `enonce` | 12 | 0,6 s | 0,6 s |
| `reverse` | 124 | 2,2 s | 3,6 s |
| `large3` | 124 | 4,1 s | 0,6 s |
| `large` | 124 | pas fini en 2 min | 1 min 42 s |

Aucun des deux ordres n'est toujours le meilleur : tout dépend de la grille.

Les 47 tests JUnit 4 sont dans `test/`.

## D'où vient ce projet

C'est un TP du cours de programmation objet de L3 informatique à Sorbonne Université (2026), que j'ai fait seule. L'énoncé, le chargement des grilles (`GrilleLoader`), le dictionnaire, les grilles et les tests viennent de l'équipe enseignante.

Après le TP, j'ai ajouté le choix de l'ordre de remplissage, le programme en ligne de commande et un tri du dictionnaire par longueur, qui a fait passer la grille de 124 mots de 19 secondes à moins de 2.
