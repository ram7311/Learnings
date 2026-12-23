package practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamEx {

	public static void main(String[] args) {
		
		ArrayList<Integer> li = new ArrayList<>();
		li.add(1);
		li.add(2);
		li.add(3);
		li.add(4);
		li.add(5);
		li.add(6);
		li.add(7);
		li.add(8);
		li.add(9);

		List<Integer> l = li.stream().filter(i->i%2==0).collect(Collectors.toList());
		System.out.println(l);
		long c = li.stream().filter(i->i%2==0).count();
		System.out.println(c);

		List<Integer> list = li.stream().map(i->i+5).collect(Collectors.toList());
		System.out.println(list);

		Optional<Integer> max = li.stream().max(Integer::compareTo);
		System.out.println(max.orElse(0));

		Optional<Integer> min = li.stream().min(Integer::compareTo);
		System.out.println(min.get());

	}

}
