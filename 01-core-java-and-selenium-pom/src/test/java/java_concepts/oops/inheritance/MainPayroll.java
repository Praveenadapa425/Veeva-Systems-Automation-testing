package java_concepts.oops.inheritance;

public class MainPayroll {
    public static void main(String[] args) {
        FullTimeEmployee f1 = new FullTimeEmployee("101","Praveen",900000,20000);

        ContractEmployee c1 = new ContractEmployee("102", "Ram" , 10,3000);


        //getSummary written once but invoked each subclass's overridden method
        System.out.println(f1.getSummary());
        System.out.println(c1.getSummary());
    }
}
