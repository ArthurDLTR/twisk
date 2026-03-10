#include <stdio.h>
#include <stdlib.h>
#include "../ressources/codeC/def.h"



int main(int argc, char** argv) {
    int nbEtapes=8;
    int nbGuichets=3;
    int nbClients=3;

    int tabJetonsGuichet[] = {1,1,1};

    int* tabRetour=start_simulation(nbEtapes, nbGuichets, nbClients,  tabJetonsGuichet);
    int* res=ou_sont_les_clients(nbEtapes, nbClients);
    printf("Les clients : ");
    for (int i = 0; i < nbClients; i++){
         printf("%d, ", res[i+1]);
    }

    printf("\n");
    while(res[(nbEtapes-1)*(nbClients+1)] != nbClients){
        res=ou_sont_les_clients(nbEtapes, nbClients);
        for (int i = 0; i < nbEtapes; i++){
            printf("étape %d %d clients: ", i, res[nbClients*(i)+1*i]);
            for (int j = 0; j < res[nbClients*(i)+1*i]; j++){
                printf("%d, ", res[nbClients*(i)+1*i+j+1]);
            }
            printf("\n");
        }
        sleep(1);
        printf("\n");
    }

    void nettoyage();

    return 0 ;
}
// clients dans l'étape i : t[i*(NB_CLIENTS+1)]