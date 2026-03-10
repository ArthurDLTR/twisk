package twisk.mondeIG;

public class ActiviteIG extends EtapeIG {
    public ActiviteIG(String nom, int larg, int haut){
        super("Activite " + nom, larg, haut);
    }

    @Override
    public Boolean estUneActivite() {
        return true;
    }


    @Override
    public void setNbJetons(int x) {}

    @Override
    public int getNbJetons(){
        return -1;
    }

    public boolean estRestreinte(){
        boolean estRestreinte = false;
        for(EtapeIG e : predecesseurs){
            if(e.estUnGuichet()){
                estRestreinte = true;
            }
        }
        return estRestreinte;
    }
}