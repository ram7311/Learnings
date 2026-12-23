package practice;

import com.tcs.java8.Employee;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamEx3 {

	public static void main(String[] args) {


		Map<Integer, com.tcs.java8.Employee> map = new TreeMap<Integer, com.tcs.java8.Employee>();
		map.put(102,new com.tcs.java8.Employee("ram",11000));
		map.put(101,new com.tcs.java8.Employee("sam",2000));
		map.put(104,new com.tcs.java8.Employee("hari",6000));
		map.put(103,new com.tcs.java8.Employee("paul",1000));


		map.entrySet().forEach(System.out::println);
		System.out.println();


		map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparing(Employee::getSal))).forEach(System.out::println);



	}

	public static List<com.tcs.java8.Employee> employees(){

		return Stream.of(
				new com.tcs.java8.Employee("ram",1000),
				new com.tcs.java8.Employee("sam",1000),
				new com.tcs.java8.Employee("sarala",1000),
				new Employee("jean",1000)).collect(Collectors.toList());


	}
}











