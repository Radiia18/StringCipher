/**
 * Алгоритмы шифрования: Caesar, Vigenere, Atbash.
 * Шифруются только латинские буквы, регистр сохраняется,
 * остальные символы (цифры, пробелы, знаки) остаются без изменений.
 */
public class Ciphers {

    // 1. Это латинская буква?
    public static boolean isLatinLetter(char c) {
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }

    // 2. Сдвиг одной буквы на shift позиций (работает и с отрицательным shift)
    public static char shiftChar(char c, int shift) {
        if (c >= 'A' && c <= 'Z') {
            return (char) ('A' + Math.floorMod(c - 'A' + shift, 26));
        }
        if (c >= 'a' && c <= 'z') {
            return (char) ('a' + Math.floorMod(c - 'a' + shift, 26));
        }
        return c;
    }

    // 3. Шифр Цезаря: шифрование
    public static String caesarEncrypt(String text, int key) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            sb.append(shiftChar(text.charAt(i), key));
        }
        return sb.toString();
    }

    // 4. Шифр Цезаря: дешифрование (сдвиг в обратную сторону)
    public static String caesarDecrypt(String text, int key) {
        return caesarEncrypt(text, -key);
    }

    // 5. Проверка ключа Виженера: непустой и только латинские буквы
    public static boolean isValidVigenereKey(String key) {
        if (key == null || key.isEmpty()) return false;
        for (int i = 0; i < key.length(); i++) {
            if (!isLatinLetter(key.charAt(i))) return false;
        }
        return true;
    }

    // 6. Общая логика Виженера: direction = 1 (шифр) или -1 (дешифр)
    private static String vigenere(String text, String key, int direction) {
        if (!isValidVigenereKey(key)) {
            throw new IllegalArgumentException("Ключ Виженера должен состоять только из латинских букв");
        }
        String k = key.toUpperCase();
        StringBuilder sb = new StringBuilder();
        int keyIndex = 0; // двигается только на буквах текста
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (isLatinLetter(c)) {
                int shift = (k.charAt(keyIndex % k.length()) - 'A') * direction;
                sb.append(shiftChar(c, shift));
                keyIndex++;
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // 7. Виженер: шифрование
    public static String vigenereEncrypt(String text, String key) {
        return vigenere(text, key, 1);
    }

    // 8. Виженер: дешифрование
    public static String vigenereDecrypt(String text, String key) {
        return vigenere(text, key, -1);
    }

    // 9. Atbash: A<->Z, B<->Y ... (сам себе обратный)
    public static String atbash(String text) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'A' && c <= 'Z') sb.append((char) ('Z' - (c - 'A')));
            else if (c >= 'a' && c <= 'z') sb.append((char) ('z' - (c - 'a')));
            else sb.append(c);
        }
        return sb.toString();
    }

    // 10. Взлом Цезаря перебором: все 26 вариантов
    public static String bruteForceCaesar(String text) {
        StringBuilder sb = new StringBuilder();
        for (int key = 1; key <= 25; key++) {
            sb.append("Key ").append(key).append(": ").append(caesarDecrypt(text, key)).append("\n");
        }
        return sb.toString();
    }

    // 11. Единая точка входа: используется и меню, и тестами
    public static String process(String mode, String algo, String key, String text) {
        boolean encrypt;
        if (mode.equalsIgnoreCase("ENCRYPT")) encrypt = true;
        else if (mode.equalsIgnoreCase("DECRYPT")) encrypt = false;
        else throw new IllegalArgumentException("Неизвестный режим: " + mode);

        switch (algo.toUpperCase()) {
            case "CAESAR":
                int shift = Integer.parseInt(key.trim());
                return encrypt ? caesarEncrypt(text, shift) : caesarDecrypt(text, shift);
            case "VIGENERE":
                return encrypt ? vigenereEncrypt(text, key.trim()) : vigenereDecrypt(text, key.trim());
            case "ATBASH":
                return atbash(text);
            default:
                throw new IllegalArgumentException("Неизвестный алгоритм: " + algo);
        }
    }
}
