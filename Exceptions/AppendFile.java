import java.io.FileOutputStream;
import java.io.IOException;

public class AppendFile {
    public static void main(String[] args) {
        FileOutputStream fos = null;
        try {
            // true = append mode
            fos = new FileOutputStream("input.txt", true);

            String content = "This line is appended to the file.\n";
            byte[] bytes = content.getBytes();

            fos.write(bytes);
            System.out.println("Data appended to file successfully.");

        } catch (IOException e) {
            System.out.println("Error appending to file: " + e.getMessage());
        } finally {
            try {
                if (fos != null) {
                    fos.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing the file.");
            }
        }
    }
}