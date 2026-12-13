package java_concepts.packages.courses;

public class Course {
    public String courseId;
    public String title ;
    public double price;

    public Course(String courseId , String title , double price){
        this.courseId = courseId;
        this.title = title;
        this.price = price;
    }

    public void applyDiscount(double percentage){
          price =price -(price * (percentage / 100.0));
    }

    public void printDetails(){
        System.out.println("CourseId: "+courseId+" | Title: "+title+" | Price: "+price);
    }
}
