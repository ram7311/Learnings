package practice;

import java.util.Optional;

//Optional is final class it will deal with NullPointerException, it has several methods to handle
public class OptionalEx1 {

	public static void main(String[] args) {
		String s1="hello";
		String s2="hi";
		
		//ways to create optional object -->empty,of,ofNullable
		

		Optional<String> o = Optional.of(s1);
		if(o.isPresent()){
			System.out.println(o.get());

		}

		Optional<String> o2 = Optional.ofNullable(s2);

		System.out.println(o2.orElse("no value"));

		System.out.println(o2.orElseThrow(()->new IllegalArgumentException("")));
		
	}

}
