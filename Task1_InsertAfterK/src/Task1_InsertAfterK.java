public class Task1_InsertAfterK {
    public static String insertAfterK(String text, int k, String toInsert) {
        if (text == null || k < 0 || k >= text.length()) {
            return text;  // или можно throw new IllegalArgumentException("Некорректное значение k")
        }

        return text.substring(0, k + 1) + toInsert + text.substring(k + 1);
    }

    public static void main(String[] args) {
        String text = "Привет, как дела сегодня?";
        int k = 7;                  // после 7-го символа
        String toInsert = " всем";

        String result = insertAfterK(text, k, toInsert);

        System.out.println("Исходный текст: " + text);
        System.out.println("Результат:      " + result);
    }
}