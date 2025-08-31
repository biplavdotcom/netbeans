import java.io.FileOutputStream;
import java.io.IOException;

public class WriteToFile {
    public static void main(String[] args) {
        String data = "Hello, this is a test message written using FileOutputStream.";

        try {
            // Write to file in the src/labwork3 folder
            FileOutputStream fos = new FileOutputStream("src/labwork3/output.txt");

            // Convert string to bytes and write to file
            byte[] bytes = data.getBytes();
            fos.write(bytes);

            // Close the stream
            fos.close();

            System.out.println("Data written to file successfully in src/labwork3/output.txt.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file:");
            e.printStackTrace();
        }
    }
}
