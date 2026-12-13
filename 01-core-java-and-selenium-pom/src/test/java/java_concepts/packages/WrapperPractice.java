package java_concepts.packages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WrapperPractice {
    public static void main(String[] args) {



        int a  = 99;

        //Autoboxing
        Integer b = a;
        //Integer b = Integer.valueOf(99);

        //unboxing
        int c = b;

        System.out.println("value of a :"+a);
        System.out.println("value of b :"+b);
        System.out.println("value of c :"+c);

        List<Integer> list = new ArrayList<>();
        list.add(b);

        // Here we passed int but due to autoboxing it converted into object
        boolean add = list.add(a);
        System.out.println(add+" "+ Arrays.asList(list));

        //int --> Integer
        //long --> Long
        //char --> Character
        //double -> Double
        //boolean -> Boolean
    }
}
