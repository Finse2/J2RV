package J2RV;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    private static final String SOURCE_FILE = "test.J2RV.txt";

    public static void main(String[] args) {
        try {
            String source = readSourceFile(SOURCE_FILE);

            Lexer lexer = new Lexer(source);
            Parser parser = new Parser(lexer.scanTokens());
            CodeGenerator generator = new CodeGenerator(parser.parse());
            
            System.out.println(generator.generate());
        } catch (FileNotFoundException e) {
            System.out.println("Could not read source file: " + e.getMessage());
        } catch (RuntimeException e) {
        	System.out.println("Error: " + e.getMessage());
        }
    }

    private static String readSourceFile(String fileName) throws FileNotFoundException {
        StringBuilder source = new StringBuilder();

        try (Scanner scanner = new Scanner(new File(fileName))) {
            while (scanner.hasNextLine()) {
                source.append(scanner.nextLine()).append('\n');
            }
        }

        return source.toString();
    }
}
