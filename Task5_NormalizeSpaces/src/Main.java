class Task5_NormalizeSpaces {
    public static void main(String[] args) {
        String text = "Привет      всем   как   дела    сегодня?";

        // Способ 1 — самый простой для первого семестра
        String result = text.replaceAll("\\s+", " ").trim();

        // Способ 2 — вручную (если запрещают регулярки)
        // String result = normalizeSpacesManually(text);

        System.out.println("Исходный текст:");
        System.out.println(text);
        System.out.println("\nПосле нормализации пробелов:");
        System.out.println(result);
    }

    // Вариант без регулярных выражений (если нужно)
    static String normalizeSpacesManually(String s) {
        StringBuilder sb = new StringBuilder();
        boolean wasSpace = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ' ' || c == '\t') {
                if (!wasSpace) {
                    sb.append(' ');
                    wasSpace = true;
                }
            } else {
                sb.append(c);
                wasSpace = false;
            }
        }

        // убираем пробел в начале и конце
        return sb.toString().trim();
    }
}