package my.coding.challenges;

import my.coding.completablefuture.Employee;

import java.util.*;

public class Tempy {
    public static void main(String[] args) {
        String in = "aaa bbbb zzzzz qwertyuiop";
        char[] ch = in.toCharArray();
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < ch.length; i++) {
            if (ch[i] == ' ') {
                continue;
            }
            if (!map.containsKey(ch[i])) {
                map.put(ch[i], 1);
            } else {
                map.put(ch[i], (map.get(ch[i]) + 1));
            }
        }
        map.entrySet().stream().filter(i -> i.getValue() != 1).forEach(j -> System.out.println(j.getKey() + " = " + j.getValue()));




/*        Employee POJO class has id, name, salary.
        write a java code using stream api to get average salary of employee
        */
       List<Employee> list = List.of(
        new Employee(1,"sai",1000),
        new Employee(1,"lai",2000),
        new Employee(1,"oai",1000),
        new Employee(1,"kai",4000));

        List<Integer> ili=Arrays.asList(1,2,3,4,5);
        OptionalDouble d = ili.stream().mapToDouble(i->(double)i).average();
        System.out.println(d.getAsDouble());
       OptionalDouble dd=list.stream().mapToDouble(Employee::getSalary).average();
        System.out.println((int)dd.getAsDouble());


        //Make collection object to immutable
        List<Integer> ili2=Collections.unmodifiableCollection(ili).stream().toList();
        System.out.println(ili2);
        ili2.add(555);
        System.out.println(ili2);


        //  1 2 3 5 8 13 21






    }
}
