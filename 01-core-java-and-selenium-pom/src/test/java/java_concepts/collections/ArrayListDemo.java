package java_concepts.collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args) {


        //taskManager code....
        ArrayList<String> tasks = new ArrayList<>();

        tasks.add("Setup DB");
        tasks.add("Write API");
        tasks.add("step3");
        tasks.add("break");
        tasks.add("Write API");
        tasks.add("depoly");
        System.out.println("intital tasks");
        System.out.println(tasks);

        System.out.println("Starting index write api");
        System.out.println(tasks.indexOf("Write API"));

        System.out.println("last index write api");
        System.out.println(tasks.lastIndexOf("Write API"));

       tasks.set(2, "Code Review");
        System.out.println(tasks);


        tasks.removeIf(task -> task.equals("Write API"));
        System.out.println(tasks);

        List<String> snapshot = List.copyOf(tasks);

        try{
            snapshot.add("Extra task");
        }catch (UnsupportedOperationException e){
            System.out.println("Blocked modification on immutable snapshot: " + e.getClass().getSimpleName());
        }





    }
}
