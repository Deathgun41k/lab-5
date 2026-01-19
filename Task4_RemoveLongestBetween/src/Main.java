class Task4_RemoveLongestBetween {
    public static void main(String[] args) {
        String text = "Привет (очень длинный текст внутри) как дела. " +
                "Второй пример [очень важная информация] здесь.";
        char start = '(';   // или '[', '<', '{'
        char end = ')';     // соответствующий закрывающий

        String result = removeLongestBetween(text, start, end);
        System.out.println("Исходный текст:");
        System.out.println(text);
        System.out.println("\nПосле удаления самой длинной подстроки между '"
                + start + "' и '" + end + "':");
        System.out.println(result);
    }

    static String removeLongestBetween(String text, char start, char end) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        int maxLen = -1;
        int maxStart = -1;
        int maxEnd = -1;

        // Сначала ищем самую длинную подходящую подстроку
        while (i < text.length()) {
            if (text.charAt(i) == start) {
                int startPos = i;
                int endPos = text.indexOf(end, i + 1);
                if (endPos != -1) {
                    int len = endPos - startPos;
                    if (len > maxLen) {
                        maxLen = len;
                        maxStart = startPos;
                        maxEnd = endPos;
                    }
                    i = endPos + 1;
                    continue;
                }
            }
            i++;
        }

        // Если нашли — удаляем
        if (maxLen != -1) {
            result.append(text.substring(0, maxStart));
            result.append(text.substring(maxEnd + 1));
            return result.toString();
        }

        return text; // ничего не нашли
    }
}