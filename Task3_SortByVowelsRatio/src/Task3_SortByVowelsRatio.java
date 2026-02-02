public class Task3_SortByVowelsRatio {
    public static String[] sortByVowelsRatio(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new String[0];
        }

        String[] words = text.split("\\s+");

        // Простая сортировка пузырьком
        for (int i = 0; i < words.length - 1; i++) {
            for (int j = 0; j < words.length - 1 - i; j++) {
                double ratio1 = getVowelsRatio(words[j]);
                double ratio2 = getVowelsRatio(words[j + 1]);

                if (ratio1 > ratio2) {
                    // меняем местами
                    String temp = words[j];
                    words[j] = words[j + 1];
                    words[j + 1] = temp;
                }
            }
        }

        return words;
    }

    static double getVowelsRatio(String word) {
        if (word == null || word.length() == 0) return 0;

        int vowelsCount = 0;
        String vowels = "аеёиоуыэюяАЕЁИОУЫЭЮЯ";

        for (int i = 0; i < word.length(); i++) {
            if (vowels.indexOf(word.charAt(i)) != -1) {
                vowelsCount++;
            }
        }

        return (double) vowelsCount / word.length();
    }

    // main можно оставить для ручного запуска
    public static void main(String[] args) {
        String text = "кот собака мышь волк птица утка гусь лиса";
        String[] sorted = sortByVowelsRatio(text);

        System.out.println("Слова, отсортированные по возрастанию доли гласных:");
        for (String word : sorted) {
            System.out.printf("%-8s (%.3f)\n", word, getVowelsRatio(word));
        }
    }
}