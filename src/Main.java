import java.util.Scanner;

/** Консольный интерфейс (меню). */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    // 15. Вывод меню
    public static void printMenu() {
        System.out.println("\n===== String Encryption / Decryption =====");
        System.out.println("1. Caesar: зашифровать");
        System.out.println("2. Caesar: расшифровать");
        System.out.println("3. Vigenere: зашифровать");
        System.out.println("4. Vigenere: расшифровать");
        System.out.println("5. Atbash (шифр и дешифр)");
        System.out.println("6. Взлом Caesar перебором (без ключа)");
        System.out.println("7. Обработать файл (результат запишется в файл)");
        System.out.println("0. Выход");
        System.out.print("Выбор: ");
    }

    // 16. Безопасное чтение целого числа
    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести целое число.");
            }
        }
    }

    // 17. Чтение строки с подсказкой
    public static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    // 18. Меню Caesar
    public static void handleCaesar(boolean encrypt) {
        String text = readLine("Введите текст: ");
        int key = readInt("Введите ключ (сдвиг): ");
        String result = encrypt ? Ciphers.caesarEncrypt(text, key) : Ciphers.caesarDecrypt(text, key);
        System.out.println("Результат: " + result);
    }

    // 19. Меню Vigenere
    public static void handleVigenere(boolean encrypt) {
        String text = readLine("Введите текст: ");
        String key = readLine("Введите ключ (латинские буквы): ");
        try {
            String result = encrypt ? Ciphers.vigenereEncrypt(text, key) : Ciphers.vigenereDecrypt(text, key);
            System.out.println("Результат: " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // 20. Меню Atbash
    public static void handleAtbash() {
        String text = readLine("Введите текст: ");
        System.out.println("Результат: " + Ciphers.atbash(text));
    }

    // 21. Меню взлома
    public static void handleBruteForce() {
        String text = readLine("Введите зашифрованный текст: ");
        System.out.print(Ciphers.bruteForceCaesar(text));
    }

    // 22. Меню работы с файлами
    public static void handleFile() {
        String in = readLine("Путь к входному файлу: ");
        String out = readLine("Путь к выходному файлу: ");
        try {
            String result = FileHandler.runRequestFile(in);
            FileHandler.writeText(out, result);
            System.out.println("Готово! Результат записан в " + out);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // 23. Главный цикл
    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": handleCaesar(true); break;
                case "2": handleCaesar(false); break;
                case "3": handleVigenere(true); break;
                case "4": handleVigenere(false); break;
                case "5": handleAtbash(); break;
                case "6": handleBruteForce(); break;
                case "7": handleFile(); break;
                case "0": running = false; System.out.println("Пока!"); break;
                default: System.out.println("Неверный пункт меню.");
            }
        }
    }
}
