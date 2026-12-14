package java_concepts.programs.q6;

import org.apache.poi.ss.formula.functions.T;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Employee> staff = Arrays.asList(
                new Employee("Asha" , "Dev", 75000 , Arrays.asList("Java" , "SQL")),
                new Employee("Ravi" , "Dev",62000, Arrays.asList("Java" , "Spring")),
                new Employee("Meena" , "QA", 48000 , Arrays.asList("Selenium" , "SQL")),
                new Employee("Kiran" , "QA", 52000 , Arrays.asList("Seleninum" , "Java")),
                new Employee("Sita" , "HR", 45000 , Arrays.asList("Recruiting")),
                new Employee("Arujun" , "HR", 58000 , Arrays.asList("Recruiting" , "Excel")),
                new Employee("Neha" , "Dev", 90000 , Arrays.asList("Java" , "AWS","Docker"))
        );


        // using the lambda comparator
//        Collections.sort(staff);


        Map<String , List<String>> map = new HashMap<>();
        for(Employee e :staff){
            String department = e.getDepartment();
            if(map.containsKey(department)){
                map.get(department).add(e.getName());
            }else{
                List<String> list = new ArrayList<>();
                list.add(e.getName());
                map.put(department , list);
            }
        }
        System.out.println(map);



        Set<String> departmentSet = new HashSet<>();
        for(Employee e : staff){
            departmentSet.add(e.getDepartment());
        }
        System.out.println(departmentSet);

        //highset in each depatment
        System.out.println("HR " +staff.stream().max(Comparator.comparing(Employee::getName)).get().getSalary());


//        System.out.println(); //distinct skills in alpbetical order using flatmap
        Validator<T> v = new Validator<T>() {
            @Override
            public boolean validate(String s) {
                if(s.length() >=6) return true;
                return false;
            }
        };


//        System.out.println(staff.stream().distinct().flatMap());



        System.out.println(v.validate("Java"));
        System.out.println(v.validate("coding"));


    }
}
