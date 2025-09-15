import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Employee implements Comparable<Employee> {
    int id;
    String name;
    String department;
    double salary;
    int age;
    List<String> skills;

    public Employee(int id, String name, String department, double salary, int age, List<String> skills) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
        this.skills = skills;
    }

    @Override
    public String toString() {
        return id + " - " + name + " (" + department + ", " + salary + ", " + age + ")";
    }

    public int compareTo(Employee other) {
        return Double.compare(other.salary,this.salary);
    }
}
//intrermediate //Filter map
//terminal //forEach collect max min  count reduce
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // --- Snake and Ladder Game Demo ---
        List<Snake> snakes = Arrays.asList(
                new Snake(14, 7),
                new Snake(31, 26),
                new Snake(38, 20)
        );
        List<Ladder> ladders = Arrays.asList(
                new Ladder(3, 22),
                new Ladder(5, 8),
                new Ladder(11, 26)
        );
        Board board = new Board(40, snakes, ladders);
        List<Player> players = Arrays.asList(
                new Player("Alice"),
                new Player("Bob")
        );
        Dice dice = new Dice(6);
        Game game = new Game(board, players, dice);
        game.play();
        // --- End Snake and Ladder Demo ---

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Alice", "IT", 60000, 28, Arrays.asList("Java", "Spring", "SQL")),
                new Employee(2, "Bob", "HR", 40000, 35, Arrays.asList("Recruitment", "Communication")),
                new Employee(3, "Charlie", "Finance", 70000, 40, Arrays.asList("Excel", "Accounting", "SQL")),
                new Employee(4, "David", "IT", 50000, 25, Arrays.asList("JavaScript", "React")),
                new Employee(5, "Eve", "Finance", 80000, 45, Arrays.asList("Excel", "Risk Analysis")),
                new Employee(6, "Frank", "IT", 45000, 23, Arrays.asList("Python", "Django"))
        );

        // streams Basic

//        Employee[]temp=(Employee[]) employees.stream().filter(s->s.department.equals("IT")).toArray(size->new Employee[size]);
//        for(Employee e:temp){
//            System.out.println(e);
//       }
//        List<String>nameList=employees.stream().map(v->v.name).toList();
//        System.out.println(nameList);

        //employees.stream().sorted((e1,e2)->(int)(e1.salary-e2.salary)).toList().forEach(s->System.out.println(s));

        //employees.stream().flatMap(e->e.skills.stream()).distinct().toList().forEach(s->System.out.println(s));

        //employees.stream().sorted().limit(2).toList().forEach(s->System.out.println(s));

        // streams medium



//        String s = "hi1 niteesh7 8 ehere dede 8";
//        String regex="\\d+";
//        Pattern p=Pattern.compile(regex);
//        Matcher matcher=p.matcher(s);
//        int sum=0;
//        while (matcher.find()) {
//            System.out.println(matcher.group());
//            sum=sum+Integer.parseInt(matcher.group());
//        }
//        System.out.println(sum);

        //using streams

//        String[]arr=s.split("");
//        int sumStream=Stream.of(arr).filter(s2->s2.matches("\\d+")).mapToInt(s3->Integer.parseInt(s3)).sum();
//        System.out.println();

        System.out.println(employees.stream().anyMatch(s->s.salary>75000));
        System.out.println(employees.stream().allMatch(s->s.salary>75000));

        Optional<Employee>minEmployee= employees.stream().min(Comparator.comparing(e->e.salary));
            String s="";


    }

}