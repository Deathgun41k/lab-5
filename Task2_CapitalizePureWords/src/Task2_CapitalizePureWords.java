public class Task2_CapitalizePureWords {
    public static String capitalizePureWords(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }

        String[] words = text.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (word.isEmpty()) continue;

            // Проверяем, состоит ли слово только из букв
            boolean onlyLetters = true;
            for (int i = 0; i < word.length(); i++) {
                char c = word.charAt(i);
                if (!Character.isLetter(c)) {
                    onlyLetters = false;
                    break;
                }
            }

            if (onlyLetters && word.length() > 0) {
                // Первая буква заглавная, остальные как есть
                String newWord = Character.toUpperCase(word.charAt(0)) + word.substring(1);
                result.append(newWord).append(" ");
            } else {
                result.append(word).append(" ");
            }
        }

        return result.toString().trim();
    }

    // main можно оставить для ручной проверки
    public static void main(String[] args) {
        String text = "привет! hello123 мир 2024 года, котик... супер!";

        String result = capitalizePureWords(text);

        System.out.println("Исходный текст:");
        System.out.println(text);
        System.out.println("\nРезультат:");
        System.out.println(result);
    }
}