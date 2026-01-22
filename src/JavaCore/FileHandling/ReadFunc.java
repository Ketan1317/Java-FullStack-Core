package JavaCore.FileHandling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;


public class ReadFunc {
    public static void main(String[] args) throws IOException {
        FileReader file = new FileReader("C:\\Users\\MANI COMPUTER LNG\\Desktop\\JAVA\\File Handling\\sample.txt");
        BufferedReader fileRead = new BufferedReader(new FileReader("C:\\Users\\MANI COMPUTER LNG\\Desktop\\JAVA\\File Handling\\sample.txt"));

        int i;
//        read() returns ->
//        Character value (0–65535) ASCII Character Value
//        OR -1 (end of file)
        while((i = file.read()) != -1){
//            System.out.println(i);
        }
        file.close();

    // Buffer Reader
        String line;
        while((line = fileRead.readLine()) != null){
            System.out.println(line);
        }

        // Can also use fileInputStream (Byte Stream) and Scanner Class


    }
}
