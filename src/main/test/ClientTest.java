import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import twisk.monde.Guichet;
import twisk.simulation.Client;

class ClientTest {
    private Client c;
    @BeforeEach
    void setUp() {
        c = new Client(20);
    }
    @Test
    void allerA() {
        Guichet g = new Guichet("test");
        c.allerA(g, 1);
        assert c.getEtape().equals(g) : "Erreur dans allerA() de la classe Client";
        assert c.getRang() == 1 : "Erreur dans allerA() de la classe Client";
    }
}