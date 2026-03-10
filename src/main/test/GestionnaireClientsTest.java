import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import twisk.monde.Activite;
import twisk.simulation.GestionnaireClients;

class GestionnaireClientsTest {
    private GestionnaireClients ges;
    @BeforeEach
    void setUp() {
        ges = new GestionnaireClients();
    }

    @Test
    void setClients(){
        ges.setClients(12, 13, 14);
        assert ges.getNbClients() == 3 : "Erreur dans setClients()";
    }

    @Test
    void allerA() {
        ges.setClients(1, 2, 3);
        Activite a = new Activite("test");
        ges.allerA(1, a, 1);
        ges.allerA(2, a, 2);
        assert a.equals(ges.getClient(0).getEtape()) : "Erreur dans allerA()";
        assert ges.getClient(0).getRang() == 1 : "Erreur dans allerA()";
        assert ges.getClient(1).getRang() == 2 : "Erreur dans allerA()";
    }
}