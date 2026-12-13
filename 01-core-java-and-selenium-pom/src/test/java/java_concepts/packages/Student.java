package java_concepts.packages;

public class Student {


    //State (Instance varibles -stored in Heap per Object)
    public String rollNo ;
    public String name;
    public  double cgpa ;


    //Constructor - Initilizes the object when we callled with 'new' Keyword.
    Student(String rollNo,String name , double cgpa){
        this.rollNo = rollNo;
        this.name = name;
        this.cgpa = cgpa;
    }

    //Behaviour - methods
    public void displayprofile(){
        System.out.println("Roll :"+rollNo+" | Name :"+name+" | CGPA :"+cgpa);
    }


}
