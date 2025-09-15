import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Employee {
    String name;
    String department;
    double salary;
    int age;

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Employee() {
    }

    public Employee( String name,double salary,String department,int age) {
        this.salary = salary;
        this.name = name;
        this.department=department;
        this.age=age;
    }

    public Employee( String name,double salary,String department) {
        this.salary = salary;
        this.name = name;
        this.department=department;
    }

    public Employee( String name,double salary) {
        this.salary = salary;
        this.name = name;
        this.department="";
    }


// Constructor, Getters
}

public class Main {
    public static void main(String[] args) {

//        ************   BASIC  **************


//        List<String>list= new ArrayList<>();
//        list.add("ds");
//        list.add("ddfd");
//        list.add("rwrw");
//        list.add("nghg");
//
//        Stream s1=list.stream();
//        list.add("hemant");
//        s1.forEach((a)->System.out.println(a));


        // filter,map,sorted,findfirst,optional,reduce,max,min,collectors,parallelstreams,

        List<Employee> employees = Arrays.asList(
                new Employee("John", 45000),
                new Employee("Alice", 75000),
                new Employee("Tom", 68000),
                new Employee("Jane", 51000),
                new Employee("Bob", 48000)
        );
        // ****************   Task: Get employee names (uppercase) earning > 50,000 and sort alphabetically.
//        employees.stream().filter((a)->a.salary>50000)
//                .map((a)->a.name.toUpperCase())
//                .sorted((a,b)->a.compareTo(b))
//                .forEach(s->System.out.println(s));


        // ****************   From a list of integers, find the first even number > 20.
//        List<Integer> numbers = Arrays.asList(5, 9, 22, 27, 30, 18);
//        numbers.stream().filter(m->m>20 && m%2==0)
//                .findFirst().ifPresent(s->System.out.println(s));

//          ****************   Join words into one string using reduce.
//        List<String> words = Arrays.asList("Java", "Stream", "API");
//        System.out.println(words.stream().reduce("",(n,m)->n.concat(m)));

//          ****************   Find the employee with the highest salary.

//        employees.stream().
//                max((a,b)-> (int)Math.signum( a.salary-b.salary))
//                .ifPresent(s->System.out.println(s.name));


//        employees.stream().
//                min((a,b)-> (a.name.length()-(b.name.length())))
//                .ifPresent(s->System.out.println(s.name));
//
//        //OR
//
//        Comparator<Employee>cmp=Comparator.comparingInt(s->s.name.length());
//        employees.stream().sorted(cmp).forEach(s->System.out.println(s.name));
//
//        Optional<Employee> smallest = employees.stream()
//                .min(Comparator.comparingInt(s->s.name.length()));
//
//        System.out.println(smallest.orElse(new Employee()).name); // Output: API

//        List<Employee> sorted = employees.stream()
//                .sorted(
//                        Comparator
//                                .comparing((Employee e) -> e.getSalary()) // sort by salary (ascending)
//                                .reversed() // make it descending
//                                .thenComparing(e -> e.getName()) // tie-breaker: name ascending
//                )
//                .collect(Collectors.toList());


        //        ************   MEDIUM  **************


        List<Employee> emp = Arrays.asList(
                new Employee("John", 60000,"IT",  28),
                new Employee("Alice", 75000,"HR",  34),
                new Employee("Bob", 48000,"IT",  26),
                new Employee("David", 88000,"Finance",  45),
                new Employee("Jane", 72000,"HR",  31),
                new Employee("Tom", 91000,"Finance",  42),
                new Employee("Jake", 51000,"IT",  30)
        );


//        "IT"      = ["John", "Bob"],
//        "HR"      = ["Alice", "Jane"],
//        "Finance" = ["David", "Tom"]

//        emp.stream().collect(Collectors.groupingBy(e->e.getDepartment()))
//                .forEach((k,v)->System.out.println(k+" : "+v));


//
//        emp.stream().collect(Collectors
//                .groupingBy(e->e.getDepartment(),
//                        Collectors.mapping(e->e.getName(),Collectors.toList())))
//                .forEach((k,v)->System.out.println(k+" : "+v));

//                "IT"      = 55000.0,
//                "HR"      = 73500.0,
//                "Finance" = 89000.0

        emp.stream().collect(Collectors
                        .groupingBy(e->e.getDepartment(),
                                Collectors.averagingDouble(e->e.getSalary())))
                .forEach((k,v)->System.out.println(k+" : "+v));


        {
            // Hard

//            "IT" = {
//                    "Low" = [Bob],
//                    "Mid" = [John]
//                },
//            "HR" = {
//                    "Mid" = [Alice, Jane]
//                },
//            "Finance" = {
//                    "High" = [David, Tom]
//                }

//            High (salary >= 80k)
//            Mid (60k ≤ salary < 80k)
//            Low (salary < 60k)
        }

        emp.stream().collect(Collectors
                        .groupingBy(e->e.getDepartment(),
                                        Collectors.groupingBy(e->{
                                            if(e.getSalary()>=80000){
                                                return "High";
                                            } else if (e.getSalary()<60000) {
                                                return "Low";
                                            }
                                            else{
                                                return "Mid";
                                            }
                                        }, Collectors.mapping(e->e.getName(),Collectors.toList())
                                        )))
                        .forEach((k,v)->System.out.println(k+" : "+v));

        //

        // Count employees per department

        emp.stream().collect(Collectors.groupingBy(e->e.getDepartment(),Collectors.counting()))
                .forEach((k,v)->System.out.println(k+" : "+v));

        // Oldest Employee per Department

        emp.stream().collect(Collectors.groupingBy(e->e.getDepartment(),
                        Collectors.maxBy((e1,e2)->e1.getAge()-e2.getAge())
                        ))
                .forEach((k,v)->System.out.println(k+" : "+v.get().getName()));







    }
}