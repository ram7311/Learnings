package my.coding.revision;

import my.coding.DTO.Student;

import java.util.*;
import java.util.stream.Collectors;

public class SP {

    public static void main(String[] args) {
        List<Student> list = Arrays.asList(
                new Student(1, "Rohit", "Mall", 30, "Male", "Mechanical Engineering", 2015, "Mumbai", 122),
                new Student(2, "Pulkit", "Singh", 56, "Male", "Computer Engineering", 2018, "Delhi", 67),
                new Student(3, "Ankit", "Patil", 25, "Female", "Mechanical Engineering", 2019, "Kerala", 164),
                new Student(4, "Satish Ray", "Malaghan", 30, "Male", "Mechanical Engineering", 2014, "Kerala", 26),
                new Student(5, "Roshan", "Mukd", 23, "Male", "Biotech Engineering", 2022, "Mumbai", 12),
                new Student(6, "Chetan", "Star", 24, "Male", "Mechanical Engineering", 2023, "Karnataka", 90),
                new Student(7, "Arun", "Vittal", 26, "Male", "Electronics Engineering", 2014, "Karnataka", 324),
                new Student(8, "Nam", "Dev", 31, "Male", "Computer Engineering", 2014, "Karnataka", 433),
                new Student(9, "Sonu", "Shankar", 27, "Female", "Computer Engineering", 2018, "Karnataka", 7),
                new Student(10, "Shubham", "Pandey", 26, "Male", "Instrumentation Engineering", 2017, "Mumbai", 98));


        System.out.println("1- Find list of students whose first name starts with alphabet A");

        List<Student> l1 = list.stream().filter(f->f.getFirstName().startsWith("A")).toList();
        System.out.println(l1);

        System.out.println("2- Group The Student By Department Names");

        Map<String, List<Student>> m1=list.stream().collect(Collectors.groupingBy(Student::getDepartmantName));
        System.out.println(m1);

        System.out.println("3- Find the total count of student using stream");

        System.out.println(list.stream().count());

        System.out.println("4- Find the max age of student");

        System.out.println(list.stream().max(Comparator.comparing(Student::getAge)).get());

        System.out.println("5- Find all departments names");

        Map<String,Long> m2 = list.stream().collect(Collectors.groupingBy(Student::getDepartmantName,Collectors.counting()));
        System.out.println(m2.keySet());

        System.out.println("6- Group The Student By Department Names - find the count of students in each dept");

        System.out.println("7- Find the list of students whose age is less than 30");

        System.out.println(list.stream().filter(i->i.getAge()<30).toList());


        System.out.println("8- Find the list of students whose rank is in between 50 and 100");

        System.out.println(list.stream().filter(i->i.getRank()>50 && i.getRank()<100).toList());

        System.out.println("9- Find the average age of male and female students");

        System.out.println(list.stream().collect(Collectors.groupingBy(Student::getGender,Collectors.averagingInt(Student::getAge))));

        System.out.println("10- Find the department who is having maximum number of students");

        Optional<Map.Entry<String, Long>> deptWithMaxStudents = list.stream().collect(Collectors.groupingBy(Student::getDepartmantName,Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue());
        deptWithMaxStudents.ifPresent(System.out::println);

        System.out.println("11- Find the Students who stays in Kerala and sort them by their names");

        System.out.println(list.stream().filter(i->i.getCity().equalsIgnoreCase("Kerala")).sorted(Comparator.comparing(Student::getFirstName)).collect(Collectors.toList()));

        System.out.println("Find the average rank in all departments");

        System.out.println(list.stream().collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.averagingInt(Student::getRank))));

        System.out.println("13- Find the highest rank in each department");

        System.out.println(list.stream().collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.minBy(Comparator.comparing(Student::getRank)))));

        System.out.println("13.1- Find the highest ranker student");

        Optional<Student> std = list.stream().min(Comparator.comparing(Student::getRank));
        std.ifPresent(System.out::println);

        System.out.println("14- Find the list of students and sort them by their rank ");

        System.out.println(list.stream().sorted(Comparator.comparing(Student::getRank)).toList());

        System.out.println("14- Find the list of students and sort them by their rank descending order");

        System.out.println(list.stream().sorted(Comparator.comparing(Student::getRank, Comparator.reverseOrder())).toList());

        System.out.println("15- Find the student who has second rank");

        System.out.println(list.stream().sorted(Comparator.comparing(Student::getRank)).skip(1).findFirst());

    }
}
