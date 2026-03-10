import org.junit.jupiter.api.Test;
import twisk.monde.Activite;
import twisk.monde.Monde;

public class MondeTest {

    public MondeTest(){}
    public  void main() {
        MondeTest md =new MondeTest();
        md.TestFonctionnement();
    }

    @Test
    public void TestFonctionnement(){
        Monde monde1=new Monde();
        Monde monde2=new Monde();

        Activite act1 = new Activite("Activité 1");
        Activite act2 = new Activite("Activité 2");
        Activite act3 = new Activite("Activité 3");

        Activite act4=new Activite("Activité 4");

        monde1.ajouter(act1,act2,act3);
        monde2.ajouter(act4,act4);

        monde1.aCommeEntree(act1,act2);
        monde2.aCommeEntree(act4);

        monde1.aCommeSortie(act3);
        monde2.aCommeSortie(act4);

        assert monde1.nbGuichets()==0:"Erreur , normalement il n'y a aucun guichet";
        assert monde1.nbEtapes()==3:"Erreur normalement il y a 3étapes0";
        assert monde2.nbGuichets()==0:"Erreur , normalement il n'y a aucun guichet";
        assert monde2.nbEtapes()==2:"Erreur normalement il y a 3étapes0";

    }
}


