package JavaCore.FileHandling;

import java.io.*;

public class renameAndCopy {
    public static void main(String[] args) {

        File file = new File("C:\\Users\\MANI COMPUTER LNG\\Desktop\\JAVA\\File Handling\\index.txt");

        if (file.exists()) {
            try (
                    BufferedReader fileRead = new BufferedReader(new FileReader(file));
                    BufferedWriter fileWrite = new BufferedWriter(new FileWriter("C:\\Users\\MANI COMPUTER LNG\\Desktop\\JAVA\\File Handling\\ok.txt"))
            ) {

                String line;
                while ((line = fileRead.readLine()) != null) {
                    fileWrite.write(line);
                    fileWrite.newLine();
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("File does not exist!");
        }
    }
}
