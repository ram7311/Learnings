package my.coding.completablefuture;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class ServiceImpl {


    public static void main(String[] args) throws ExecutionException, InterruptedException {

        CompletableFuture<List<Employee>> employees = CompletableFuture.supplyAsync(ServiceImpl::getEmployees)
                .handle((result,ex)->{
                    if(ex!=null){
                        System.out.println("Error occurred");
                        Arrays.asList();
                    }
                    return result;
                });
        CompletableFuture<List<Department>> department = CompletableFuture.supplyAsync(ServiceImpl::getDepartments);

        //it will wait to complete the above 2 executions
        CompletableFuture.allOf(employees,department).join();


        employees.get().forEach(System.out::println);
        department.get().forEach(System.out::println);

    }
    // Method to get a list of Employee objects
    public static List<Employee> getEmployees() {
        for(int i = 0;i<=1000;i++){
            int i1 = 1000 / i;
            System.out.println("m---1");
        }
        return Arrays.asList(
                new Employee(1, "John Doe", 50000),
                new Employee(2, "Jane Smith", 60000),
                new Employee(3, "Jack Johnson", 70000)
        );
    }

    // Method to get a list of Department objects
    public static List<Department> getDepartments() {
        for(int i = 1;i<=1000;i++){
            System.out.println("m---2");
        }
        return Arrays.asList(
                new Department(101, "HR", 10),
                new Department(102, "Finance", 20),
                new Department(103, "IT", 30)
        );
    }

}
