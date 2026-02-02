import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Task5_NormalizeSpacesTest {

    @Test
    void testTask5_NormalizeMultipleSpaces() {
        String text = "Привет   всем  как   дела";
        String result = Task5_NormalizeSpaces.normalizeSpacesManually(text);
        String[] words = result.split(" ");
        assertEquals(4, words.length);
    }
}