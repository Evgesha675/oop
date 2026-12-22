import java.io.File;
import java.io.FileNotFoundException;

public class Main {
    static void check(int num) throws FileNotFoundException {
        File folder = new File("F:\\codes\\oop\\" + num);
        File[] files = folder.listFiles();
        boolean hasFile = false;
        if (files != null) {
            for (int i = 0; i < files.length; i++) {
                if (files[i].isFile()) {
                    hasFile = true;
                }
            }
        }
        if (!hasFile) {
            throw new FileNotFoundException("Братан, ты не сделал задание номер " + num);
        }
    }

    public static void main(String[] args) {
        boolean allOk = true;
        for (int i = 1; i <= 4; i++) {
            try {
                check(i);
            } catch (FileNotFoundException e) {
                System.out.println(e.getMessage());
                allOk = false;
            }
        }
        if (allOk) {
            System.out.println("Всё замечательно!");
        }
    }
}
