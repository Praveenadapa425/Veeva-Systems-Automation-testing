package java_concepts.io.csv;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class AppendCSV {
    public static void main(String[] args) {
        String filepath = "./src/test/java/java_concepts/io/csv/students.csv";
        File file = new File(filepath);

        // while creating the file writer only we need pass the append true
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(file,true))){


            //Both write and append works same way as overwriting or the appending data
            //it depends upon the file write (file , true);
            writer.write("4,Ram,45");
            writer.newLine();

            writer.append("5,Hanu,88");
            writer.newLine();
            System.out.println("Data appended sucessfully");

        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
