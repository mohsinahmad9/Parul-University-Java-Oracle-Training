import java.io.FileOutputStream;
import java.io.IOException;

public class WriteFile {
    public static void main(String[] args) {
        FileOutputStream fos = null;
        try {
            fos = new FileOutputStream("input2.txt"); // overwrite mode

            String content = "\nExcellent";
            byte[] bytes = content.getBytes();

            fos.write(bytes);
            System.out.println("Data written to file successfully.");

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        } finally 
		{
           try{
               fos.close();
		   }
		   catch(Exception e){}
            
        }
    }
}