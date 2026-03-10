import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import twisk.monde.Guichet;

class GuichetTest {
    private Guichet guichet;

    @BeforeEach
    void setUp() {
        guichet = new Guichet("Guichet test");
    }

    @Test
    void estUnGuichet() {
        assert guichet.estUnGuichet() : "Le Guichet devrait être identifié comme un Guichet";
    }

    @Test
    void estUneActivite() {
        assert !guichet.estUneActivite() : "Le Guichet ne devrait pas être identifié comme une Activité";
    }



}