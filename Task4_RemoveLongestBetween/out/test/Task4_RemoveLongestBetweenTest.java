import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Task4_RemoveLongestBetweenTest {

    @Test
    void testTask4_RemoveOneBracketPair() {
        String text = "Текст (удалить это) конец";
        char start = '(';
        char end = ')';
        String result = Task4_RemoveLongestBetween.removeLongestBetween(text, start, end);
        String[] parts = result.split(" ");
        assertEquals(3, parts.length);
    }
}