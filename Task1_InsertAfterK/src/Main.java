class Task1_InsertAfterK {
    public static void main(String[] args) {
        String text = "Привет, как дела сегодня?";
        int k = 7;                  // после 7-го символа
        String toInsert = " всем";

        if (k >= 0 && k < text.length()) {
            String result = text.substring(0, k + 1) + toInsert + text.substring(k + 1);
            System.out.println("Исходный текст: " + text);
            System.out.println("Результат:      " + result);
        } else {
            System.out.println("Некорректное значение k");
        }
    }
}