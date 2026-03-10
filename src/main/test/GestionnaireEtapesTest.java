import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import twisk.monde.Activite;
import twisk.monde.GestionnaireEtapes;

import static org.junit.jupiter.api.Assertions.*;

class GestionnaireEtapesTest {
    private GestionnaireEtapes gestionnaireEtapes;

    @BeforeEach
    void setUp() {
        gestionnaireEtapes = new GestionnaireEtapes();
    }

    @Test
    void nbEtapes() {

        Activite act1 = new Activite("Activité 1");
        Activite act2 = new Activite("Activité 2");
        Activite act3 = new Activite("Activité 3");
        gestionnaireEtapes.ajouter(act1, act2, act3);
        assert gestionnaireEtapes.nbEtapes() == 3 : "Le nb d'activités ajoutées pas correct";
    }

    @Test
    void getEtape() {
        Activite act1 = new Activite("Activité 1");
        Activite act2 = new Activite("Activité 2");
        Activite act3 = new Activite("Activité 3");
        gestionnaireEtapes.ajouter(act1, act2, act3);


        assertSame(act1, gestionnaireEtapes.getEtape(0), "L'activité récupérée  pas celle ajoutée");
        assertSame(act2, gestionnaireEtapes.getEtape(1), "L'activité récupérée  pas celle ajoutée");
        assertSame(act3, gestionnaireEtapes.getEtape(2), "L'activité récupérée  pas celle ajoutée");
    }
}