import java.io.File;
import java.util.Arrays;

/** Запускает все тесты из tests/input, сравнивает с tests/expected, пишет результат в tests/output. */
public class TestRunner {

    // 24. Сравнение результата с ожидаемым (без учёта пробелов по краям)
    public static boolean matches(String actual, String expected) {
        return actual.trim().equals(expected.trim());
    }

    public static void main(String[] args) throws Exception {
        File[] files = new File("tests/input").listFiles((d, name) -> name.endsWith(".txt"));
        if (files == null || files.length == 0) {
            System.out.println("Тесты не найдены в tests/input");
            return;
        }
        Arrays.sort(files);
        int passed = 0;
        for (File f : files) {
            String name = f.getName();
            String actual = FileHandler.runRequestFile(f.getPath());
            FileHandler.writeText("tests/output/" + name, actual);
            String expected = String.join("\n", FileHandler.readLines("tests/expected/" + name));
            boolean ok = matches(actual, expected);
            if (ok) passed++;
            System.out.println((ok ? "PASS  " : "FAIL  ") + name);
            if (!ok) {
                System.out.println("   expected: " + expected);
                System.out.println("   actual:   " + actual);
            }
        }
        System.out.println("\nИтого: " + passed + " / " + files.length);
    }
}
