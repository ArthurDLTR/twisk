import org.junit.jupiter.api.BeforeEach;
import twisk.monde.Activite;
import twisk.monde.Guichet;

class ActiviteTest {
    private Activite act;

    @BeforeEach
    void setUp() {
        act = new Activite("Activite test");
    }

    @org.junit.jupiter.api.Test
    void nbSuccesseurs() {
        // Création de deux étapes pour ajouter en tant que successeurs
        Guichet guigui = new Guichet("Guichet test");
        Activite activititi = new Activite("Activite successeur");

        act.ajouterSuccesseur(guigui, activititi);

        assert act.nbSuccesseurs() == 2 : "ajouterSuccesseurs() de Etape non fonctionnel";
    }
}
