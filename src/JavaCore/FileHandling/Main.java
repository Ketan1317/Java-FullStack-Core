package JavaCore.FileHandling;
import java.io.*;
import java.sql.SQLException;

// Excption : 1. Checked : checked at compile time
//            2. Unchecked : checked at runtime only
public class Main {
    public static void main(String[] args)  {
        // This does NOT create a file
        //It only creates a reference (pointer) to a file path
        File file = new File("C:\\Users\\MANI COMPUTER LNG\\Desktop\\JAVA\\File Handling\\sample.txt");
        try {
            if (file.createNewFile()) {
                // Checks if the file exists
                //If not exists → creates the file → returns true
                //If already exists → does nothing → returns false
                System.out.println("File created");
            } else {
                System.out.println("File already exists");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}