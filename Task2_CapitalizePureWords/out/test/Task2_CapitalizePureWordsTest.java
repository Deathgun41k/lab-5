import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Task2_CapitalizePureWordsTest {

    @Test
    void testTask2_CapitalizeSimpleText() {
        String text = "привет как дела";
        String result = Task2_CapitalizePureWords.capitalizePureWords(text);
        String[] words = result.split(" ");
        assertEquals(3, words.length);
    }
}