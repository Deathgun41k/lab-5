import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Task3_SortByVowelsRatioTest {

    @Test
    void testTask3_SortThreeWords() {
        String text = "кот мышь утка";
        String[] result = Task3_SortByVowelsRatio.sortByVowelsRatio(text);
        assertEquals(3, result.length);
    }
}