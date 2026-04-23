# Exercices Java : Incrémentation et Tableaux

## Membres du groupe
* MAMITIANA Raphaël Juste Lala
* RASOLOLOLANDISOA Rosia Christinah

## Description

Ce document contient une série d’exercices pratiques en **Java** pour maîtriser :

* Les opérateurs de **pré-incrémentation (`++i`)** et **post-incrémentation (`i++`)**
* La manipulation des **tableaux à une dimension**
* Les algorithmes de **tri** et de **recherche** dans les tableaux

Ces exercices sont adaptés aux étudiants débutants/intermédiaires qui souhaitent mieux comprendre la logique de programmation en Java et améliorer leur capacité à manipuler des structures de données simples.

## Objectifs pédagogiques

À la fin de ces exercices, vous serez capable de :

* Comprendre la différence entre `i++` et `++i`
* Prédire le résultat d’expressions utilisant l’incrémentation
* Déclarer, initialiser et parcourir un tableau
* Effectuer des opérations sur les tableaux (somme, min, max, copie)
* Implémenter des algorithmes classiques de tri
* Réaliser des recherches dans un tableau

---

# Partie 1 : Pré-incrémentation et Post-incrémentation

## Exercice 1

```java
int i = 2;
int res = i++;
```

Donner les valeurs finales de `i` et `res`.

## Exercice 2

```java
int i = 2;
int res = ++i;
```

Donner les valeurs finales de `i` et `res`.

## Exercice 3

```java
int i = 5;
int res = i++ + ++i;
```

Calculer les valeurs finales.

## Exercice 4

```java
int i = 1;
int res = ++i + ++i;
```

Expliquer le résultat.

## Exercice 5

Réécrire l’expression suivante sans utiliser `++` :

```java
int i = 3;
int res = i++ + 2;
```

---

# Partie 2 : Tableaux (1 dimension)

## Exercice 6

Déclarer un tableau de 5 entiers et l’initialiser avec les valeurs de votre choix.

## Exercice 7

Écrire un programme qui affiche tous les éléments d’un tableau.

## Exercice 8

Calculer la somme des éléments d’un tableau.

## Exercice 9

Trouver le maximum et le minimum dans un tableau.

## Exercice 10

Copier les éléments d’un tableau dans un autre tableau.

---

# Partie 3 : Tri et Recherche

## Exercice 11 : Tri par sélection

Implémenter l’algorithme du **selection sort**.

### Principe

* Trouver le plus petit élément
* L’échanger avec le premier élément
* Répéter pour le reste du tableau

---

## Exercice 12 : Tri à bulles

Implémenter le **bubble sort**.

### Principe

Comparer deux éléments adjacents et les échanger si nécessaire.

---

## Exercice 13 : Tri par insertion

Expliquer le principe du **insertion sort**.

### Principe

* Prendre un élément
* L’insérer dans la partie déjà triée
* Répéter jusqu’à la fin

---

## Exercice 14 : Recherche linéaire

Implémenter une recherche linéaire dans un tableau.

### Principe

Parcourir chaque élément jusqu’à trouver la valeur recherchée.

---

## Exercice 15 : Recherche binaire

Implémenter une recherche binaire dans un tableau trié.

### Principe

* Comparer avec l’élément du milieu
* Réduire la zone de recherche
* Répéter jusqu’à trouver l’élément

---

## Structure recommandée du projet

```
EVALUATION/
│
├── Partie_1/
│   ├── Incrementation.java
│   └── Main1.java
│
├── Partie_2/
│   ├── Main2.java
│   ├── Tableaux.java
│   └── TriEtRecherche.java
│
└── README.md

```

