import java.io.*;

public class t2 {
    public static void main(String[] args) {
        try {
            FileInputStream inputFile = new FileInputStream("input.txt");
            FileOutputStream outputFile = new FileOutputStream("output.txt");

            int data;
            while ((data = inputFile.read()) != -1) {
                outputFile.write(data);
            }

            inputFile.close();
            outputFile.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}