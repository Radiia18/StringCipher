import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * Работа с файлами.
 * Формат входного файла:
 *   строка 1: ENCRYPT или DECRYPT
 *   строка 2: CAESAR, VIGENERE или ATBASH
 *   строка 3: ключ (для ATBASH пишем "-")
 *   строка 4 и далее: текст
 */
public class FileHandler {

    // 12. Прочитать все строки файла
    public static List<String> readLines(String path) throws IOException {
        return Files.readAllLines(Paths.get(path), StandardCharsets.UTF_8);
    }

    // 13. Записать текст в файл
    public static void writeText(String path, String text) throws IOException {
        Files.write(Paths.get(path), (text + System.lineSeparator()).getBytes(StandardCharsets.UTF_8));
    }

    // 14. Разобрать файл-запрос и выполнить шифрование/дешифрование
    public static String runRequestFile(String inputPath) throws IOException {
        List<String> lines = readLines(inputPath);
        if (lines.size() < 4) {
            throw new IllegalArgumentException("Файл должен содержать минимум 4 строки (режим, алгоритм, ключ, текст)");
        }
        String mode = lines.get(0).trim();
        String algo = lines.get(1).trim();
        String key = lines.get(2).trim();
        String text = String.join("\n", lines.subList(3, lines.size()));
        return Ciphers.process(mode, algo, key, text);
    }
}
