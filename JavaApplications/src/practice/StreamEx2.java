package practice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamEx2 {

	public static void main(String[] args) {
		
		ArrayList<Integer> a = new ArrayList<Integer>();
		a.add(0);
		a.add(25);
		a.add(15);
		a.add(10);
		a.add(20);
		a.add(5);

		 List<Integer> a1 = a.stream().sorted((i1,i2)->(i1<i2?-1:i1>i2?1:0)).collect(Collectors.toList());

		List<Integer> a2 = a.stream().sorted(Integer::compareTo).collect(Collectors.toList());

		System.out.println(a2);

		List<Integer> a3 = a.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(a3);
		List<Integer> a4 = a.stream().sorted(Comparator.naturalOrder()).collect(Collectors.toList());

		List<Integer> a5 = a.stream().sorted((i1,i2)->i2.compareTo(i1)).collect(Collectors.toList());
		System.out.println(a5);


		System.out.println(a4);

		ArrayList<String> b = new ArrayList<String>();
		b.add("X");
		b.add("C");
		b.add("B");
		b.add("A");
		b.add("Z");
		b.add("D");

		List<String> a6 = b.stream().sorted((i1,i2)->i2.compareTo(i1)).collect(Collectors.toList());
		System.out.println(a6);

		

		
	}

}
