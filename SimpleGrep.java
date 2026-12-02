import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SimpleGrep {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: search <pattern> <file>");
            return;
        }

        String pattern = args[0];
        String filePath = args[1];

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 1;
            while ((line = br.readLine()) != null) {
                if (line.contains(pattern)) {
                    System.out.println(lineNumber + ": " + line);
                }
                lineNumber++;
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
