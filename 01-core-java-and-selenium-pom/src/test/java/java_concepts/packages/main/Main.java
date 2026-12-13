package java_concepts.packages.main;

import java_concepts.packages.courses.Course;

public class Main{
    public  static void main(String[] args){
        Course c1 = new Course("101","Java Masterclass",2000.0);
        Course c2 = new Course("102","DSA Bootcamp",3000);

        System.out.println("Before appling discount:");
        c1.printDetails();
        c2.printDetails();

        c1.applyDiscount(10);

        System.out.println("After applying discount to 101");
        c1.printDetails();
        c2.printDetails();
    }
}
