package my.coding.streams;

import my.coding.DTO.Employee;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class StreamPracticeEmployee {


    static List<Employee> employeeList = Arrays.asList(

            new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0),
            new Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0),
            new Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0),
            new Employee(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0),
            new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0),
            new Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0),
            new Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0),
            new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0),
            new Employee(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0),
            new Employee(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5),
            new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0),
            new Employee(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0),
            new Employee(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0),
            new Employee(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5),
            new Employee(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0),
            new Employee(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0),
            new Employee(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));


    public static void main(String[] args) {
        System.out.println("Query 3.1 : How many male and female employees are there in the organization?");
        employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting())).entrySet().forEach(System.out::println);

        System.out.println("Query 3.2 : Print the name of all departments in the organization?");

        employeeList.stream().map(Employee::getDepartment).forEach(System.out::println);

        System.out.println("Query 3.3 : What is the average age of male and female employees?");

        employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingInt(Employee::getAge))).entrySet().forEach(System.out::println);

        System.out.println("Query 3.4 : Get the details of highest paid employee in the organization?");

        Optional<Employee> maxSal = employeeList.stream().max(Comparator.comparing(Employee::getSalary));
        maxSal.ifPresent(System.out::println);

        System.out.println("Query 3.5 : Get the names of all employees who have joined after 2015?");
        employeeList.stream().filter(i->i.getYearOfJoining()>2015).forEach(System.out::println);


        System.out.println("Query 3.6 : Count the number of employees in each department?\n");

        employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting())).entrySet().forEach(System.out::println);

        System.out.println("Query 3.7 : What is the average salary of each department?\n");

        employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary))).entrySet().forEach(System.out::println);

        System.out.println("Query 3.8 : Get the details of youngest male employee in the product development department?");

        Map<String, Optional<Employee>> youngestEmployee = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.minBy(Comparator.comparing(Employee::getAge))));
        youngestEmployee.get("Product Development").ifPresent(System.out::println);

        // Best approach then above
        employeeList.stream().filter(i->i.getDepartment().equalsIgnoreCase("Product Development")).min(Comparator.comparingInt(Employee::getAge)).ifPresent(System.out::println);

        System.out.println("Query 3.9 : Who has the most working experience in the organization?\n ");

        employeeList.stream().min(Comparator.comparingInt(Employee::getYearOfJoining)).ifPresent(System.out::println);

        LocalDate today = LocalDate.now();
        Optional<Integer> maxE=employeeList.stream().map(i->today.getYear()-i.getYearOfJoining()).max(Comparator.naturalOrder());
        maxE.ifPresent(System.out::println);

        System.out.println("Query 3.10 : How many male and female employees are there in the sales and marketing team? \n");

        employeeList.stream().filter(i->i.getDepartment().equalsIgnoreCase("Sales And Marketing")).collect(Collectors.groupingBy(Employee::getGender, Collectors.counting())).entrySet().forEach(System.out::println);

        System.out.println("Query 3.11 : What is the average salary of male and female employees? \n");

        employeeList.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getSalary))).entrySet().forEach(System.out::println);

        System.out.println("Query 3.12 : List down the names of all employees in each department? \n");

        employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment)).forEach((key, value) -> {
            System.out.println("--------" + key + "--------");
            value.forEach(o->{
                System.out.println(o.getName());
            });
        });

        System.out.println("Query 3.13 : What is the average salary and total salary of the whole organization?");


        OptionalDouble avgsal = employeeList.stream().mapToDouble(Employee::getSalary).average();
        avgsal.ifPresent(System.out::println);

        double sumsal = employeeList.stream().mapToDouble(Employee::getSalary).sum();

        System.out.println(sumsal);

        //Best
        DoubleSummaryStatistics statistics = employeeList.stream().collect(Collectors.summarizingDouble(Employee::getSalary));
        System.out.println("---------DoubleSummaryStatistics------\n"+statistics.getAverage());
        System.out.println(statistics.getSum());

        System.out.println("Query 3.14 : Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years.\n");

        Map<Boolean, List<Employee>> separate = employeeList.stream().collect(Collectors.partitioningBy(i->i.getAge()<=25));

        System.out.println("------Younger employees------\n"+separate.get(true));
        System.out.println("------Older employees------\n"+separate.get(false));

        System.out.println("Query 3.15 : Who is the oldest employee in the organization? What is his age and which department he belongs to?\n");

        Optional<Employee> e= employeeList.stream().max(Comparator.comparingInt(Employee::getAge));
        if(e.isPresent()){
            System.out.printf("Name: %s\n",e.get().getName());
            System.out.printf("Age: %s %n",e.get().getAge());
            System.out.printf("Dept: %s",e.get().getDepartment());
        }

    }

}
