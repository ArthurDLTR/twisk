import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import twisk.exceptions.MondeException;
import twisk.monde.Activite;
import twisk.monde.Guichet;
import twisk.mondeIG.MondeIG;
import twisk.mondeIG.SimulationIG;

class SimulationIGTest {
    private SimulationIG s;
    @BeforeEach
    void setUp() {
        s = new SimulationIG(new MondeIG());
    }

    @Test
    void verifierMondeIG() {
        Activite a = new Activite("etape test");
        Guichet g = new Guichet("guichet test");
        s.getMonde().ajouter("Activite");
    }
}