package java_concepts.programs.q4;

import java_concepts.interfaces.extends_demo.B;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<LibrayItem> items = List.of(new Book("1","Java") , new DVD("2","Marvel"), new Magzine("3" ,"ISRO"));

        for(LibrayItem i : items){
            System.out.println(i.getId()+" "+i.getTitle()+" "+i.calculateFine(5));

        }
    }
}
