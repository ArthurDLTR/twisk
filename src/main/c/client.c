#include <stdio.h>
#include <stdlib.h>
#include "../ressources/codeC/def.h"

#define ENTREE 0
#define GUICHET 1
#define ACT 2
#define GUICHET_2 3
#define ACT_2 4
#define GUICHET_3 5 //q4
#define ACT_3 6  //q4
#define SORTIE 7

#define SEM1 1
#define SEM2 2
#define SEM3 3 //q4

#define MAX_DELAI 5
#define MIN_DELAI 1

void simulation(int ids){

    // Entrée dans le monde
    entrer(ENTREE);    //Q5
    delai(MAX_DELAI, MIN_DELAI);

    // 1er guichet
    transfert(ENTREE, GUICHET);
    delai(MAX_DELAI, MIN_DELAI);
    P(ids, SEM1);

    // Passage à la première activité
    transfert(GUICHET, ACT);
    delai(MAX_DELAI, MIN_DELAI);
    V(ids, SEM1);
    // Passage au second guichet
    transfert(ACT, GUICHET_2);
    delai(MAX_DELAI, MIN_DELAI);
    P(ids, SEM2);
    // Passag*e à la seconde activité
    transfert(GUICHET_2, ACT_2);
    delai(MAX_DELAI, MIN_DELAI);
    V(ids, SEM2);

  // Passage au troisième guichet
      transfert(ACT_2, GUICHET_3);
      delai(MAX_DELAI, MIN_DELAI);
      P(ids, SEM3);

  // Passage à la troisième activité Q4
      transfert(GUICHET_3, ACT_3);  //q4
      delai(MAX_DELAI, MIN_DELAI); //q4
      V(ids, SEM3);    //q4


    // Sortie du monde
    transfert(ACT_3, SORTIE); //Q5
}

// Q6 les lignes qui seront tjr identiques sont :   delai(MAX_DELAI, MIN_DELAI);  : appel fonction P et V  alors que : entrer(ENTREE) , transfert etc dependent du monde