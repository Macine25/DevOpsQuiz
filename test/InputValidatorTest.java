import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InputValidatorTest {

    @Test
    public void testReponseValide() {
        assertTrue(InputValidator.estReponseValide("A"));
        assertTrue(InputValidator.estReponseValide("d"));
        assertTrue(InputValidator.estReponseValide(" B "));
    }

    @Test
    public void testSaisieInvalide() {
        assertFalse(InputValidator.estReponseValide("x"));
        assertFalse(InputValidator.estReponseValide("7"));
        assertFalse(InputValidator.estReponseValide("AB"));
        assertFalse(InputValidator.estReponseValide(""));
        assertFalse(InputValidator.estReponseValide(null));
    }

    @Test
    public void testCategorieValide() {
        assertFalse(InputValidator.estCategorieValide("Docker"));
        assertTrue(InputValidator.estCategorieValide("git"));
        assertFalse(InputValidator.estCategorieValide("Cuisine"));
        assertFalse(InputValidator.estCategorieValide(null));
    }

    @Test
    public void testChoixMenuEtPseudo() {
        assertTrue(InputValidator.estChoixMenuValide("1"));
        assertFalse(InputValidator.estChoixMenuValide("5"));
        assertTrue(InputValidator.estPseudoValide("Abderahim"));
        assertFalse(InputValidator.estPseudoValide("   "));
        assertFalse(InputValidator.estPseudoValide("a;b"));
    }
}
