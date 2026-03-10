import org.junit.jupiter.api.BeforeEach;
import twisk.monde.Activite;
import twisk.monde.Guichet;

class EtapeTest {
    private Activite act;
    @BeforeEach
    void setUp() {
        act = new Activite("Etape test");
    }

    @org.junit.jupiter.api.Test
    void nbSuccesseurs() {
        Guichet guigui = new Guichet("Guichet test");
        Activite acti = new Activite("Actimel test");
        act.ajouterSuccesseur(guigui, acti);
        assert act.nbSuccesseurs() == 2 : "ajouterSuccesseurs() de Etape non fonctionnel";
    }
}