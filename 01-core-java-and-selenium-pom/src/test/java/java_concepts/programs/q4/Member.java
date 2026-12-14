package java_concepts.programs.q4;

import java.util.List;

public class Member {

    List<LibrayItem> items;

    public void borrowItem(LibrayItem item){
        items.add(item);
    }

    public void returnItem(LibrayItem item , int daysLate){

    }
}
