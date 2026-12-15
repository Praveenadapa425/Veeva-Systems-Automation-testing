package java_concepts.io.csv;

import java.io.*;

public class WriteCSV {
    public static void main(String[] args) {

        String filepath = "./src/test/java/java_concepts/io/csv/students.csv";
        File file = new File(filepath);
        try(
             BufferedWriter writer = new BufferedWriter(new FileWriter(file))
        ){
            writer.write("ID,Name,Marks");
            writer.newLine();

            writer.write("1,Praveen,86");
            writer.newLine();

            writer.write("2,Chandan,99");
            writer.newLine();

            writer.append("3,swamy,100");
            writer.newLine();

            System.out.println("Data writen sucessfully");

        }catch(IOException e){
            System.out.println(e.getMessage());
        }









    }
}
