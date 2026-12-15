package java_concepts.io.csv;

import java.io.File;
import java.io.IOException;

public class CreateCSV {
    public static void main(String[] args) {


        String filepath = "./src/test/java/java_concepts/io/csv/students.csv";
        File file = new File(filepath);

        try {
            if(file.createNewFile()){
                System.out.println("CSV File created.");
            }else{
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
//            throw new RuntimeException("location not valid");
            System.out.println(e.getMessage());
//            e.printStackTrace();
        }
    }
}
