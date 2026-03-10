package twisk.simulation;

import twisk.monde.Etape;

import java.util.ArrayList;
import java.util.Iterator;

public class GestionnaireClients implements Iterable<Client> {
    /**
     * Une liste de clients
     */
    private ArrayList<Client> clients;

    /**
     * Constructeur de GestionnaireClients
     */
    public GestionnaireClients(){
        this.clients = new ArrayList<Client>();
    }

    public void setClients(int... tabClients){
        for (int num : tabClients) {
            this.clients.add(new Client(num));
        }
    }

    /**
     * Met à jour les attributs etape et rang d'un client
     * @param numeroClient numero du client dont les attributs doivent être mis à jour
     * @param etape Etape dans laquelle se trouve le client
     * @param rang le rang du client dans la file d'attente
     */
    public void allerA(int numeroClient, Etape etape, int rang){
        //Mise à jour des attributs etape et rang du client
        for(Client c : this.clients){
            if (c.getNumero() == numeroClient){
                c.allerA(etape, rang);
            }
        }
    }

    /**
     * Fait le ménage dans les clients
     */
    void nettoyer(){
        //Ménage dans les clients
    }

    /**
     * Itérateur de Client
     * @return l'iterator de la collection clients
     */
    @Override
    public Iterator<Client> iterator(){
        return this.clients.iterator();
    }

    /**
     * Getter de la liste des clients
     * @return une liste de clients
     */
    public ArrayList<Client> getClients() {
        return clients;
    }

    /**
     * Getter d'un client
     * @param i l'indice du client dans la liste
     * @return un client se trouvant à l'indice i
     */
    public Client getClient(int i){
        return this.clients.get(i);
    }

    /**
     * Getter du nombre de clients
     * @return un entier qui la taille de la liste de clients
     */
    public int getNbClients(){
        return this.clients.size();
    }
}
