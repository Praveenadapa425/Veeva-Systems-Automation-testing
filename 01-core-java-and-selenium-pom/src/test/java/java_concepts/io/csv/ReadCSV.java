package java_concepts.io.csv;

import java.io.*;

public class ReadCSV {
    public static void main(String[] args)  {
        String filepath = "./src/test/java/java_concepts/io/csv/students.csv";
        File file = new File(filepath);

        try(BufferedReader reader = new BufferedReader(new FileReader(file));
        ){
            String line;
            while((line = reader.readLine()) != null){
                System.out.println(line);
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }


    }
}
