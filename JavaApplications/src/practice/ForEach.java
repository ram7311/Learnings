package practice;

import java.util.*;
import java.util.Map.Entry;


public class ForEach {

	public static void main(String[] args) {

		ArrayList<String> l = new ArrayList<>();
		l.add("Ram");
		l.add("Sam");
		l.add("Mounica");
		l.add("Indhira");
		l.add("Jinta");
		l.add("Srinu");

		l.forEach(System.out::println);
		System.out.println();

		HashMap<Integer, String> map = new HashMap<>();
		map.put(3,"Ram");
		map.put(2,"Sam");
		map.put(5,"Mounica");
		map.put(4,"Indhira");
		map.put(1,"Srinu");
		map.put(100,"Gopal");
		map.put(200,"Chandu");

		for (Entry<Integer, String> entry : map.entrySet()){

			System.out.println(entry.getKey()+"------"+entry.getValue());

		}
		System.out.println();

		map.forEach((key, value) -> System.out.println(key + "---===" + value));
		System.out.println();

		map.entrySet().forEach(System.out::println);

		ArrayList<Entry<Integer, String>> li = new ArrayList<>(map.entrySet());
		//Collections.sort(li,(e1,e2)->e1.getKey().compareTo(e2.getKey()));

		Collections.sort(li,(e1,e2)->e2.getKey().compareTo(e1.getKey()));
		System.out.println();
		li.forEach(System.out::println);

		Collections.sort(li, (e1,e2)->e1.getValue().compareTo(e2.getValue()));
		System.out.println();
		li.forEach(System.out::println);


	}

}
