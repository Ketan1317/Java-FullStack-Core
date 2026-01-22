package JavaCore.FileHandling;
import java.io.*;

public class WriteFunc {
    public static void main(String[] args) throws IOException {
//        File file = new File("C:\\Users\\MANI COMPUTER LNG\\Desktop\\JAVA\\File Handling\\sample.txt");
//        if(file.exists()){
//            System.out.println(file.canRead());
//            System.out.println(file.canWrite());
//            System.out.println(file.getAbsolutePath());
//            System.out.println(file.getName());
//            System.out.println(file.length());
//        }
//        else{
//            System.out.println("File doesn't exists");
//        }

         try {
             // FileWriter constructor throws checked exception (IOException)
             // Object creation must be inside try-catch or method must use throws
             FileWriter file = new FileWriter("C:\\Users\\MANI COMPUTER LNG\\Desktop\\JAVA\\File Handling\\sample.txt");

             try{
                 file.write("Ketan Goyal");
             }
             finally{
                 file.close();
             }
             System.out.println("File Successfully written");

         } catch (IOException e) {
             throw new RuntimeException(e);
         }

        //Writing large text files efficiently
        // A buffer is a temporary memory area used to store data before actual reading or writing happens.
        BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Users\\MANI COMPUTER LNG\\Desktop\\JAVA\\File Handling\\sample.txt"));
        bw.write("Hello");
        bw.newLine();
        bw.close();
//        Faster than FileWriter
//        Uses internal buffer
//        Text only


//        Images, audio, pdf, video, binary files
        FileOutputStream fos = new FileOutputStream("data.bin");
        fos.write(65); // writes 'A'
        fos.close();

//        Writes bytes (0–255)
//        No character encoding
//        Can write any file type


        // BufferedWriter → Large text files
        // FileOutputStream → Binary files
        // PrintWriter → Clean, formatted text output






    }
}
