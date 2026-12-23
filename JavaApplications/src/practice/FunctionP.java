package practice;
import java.util.function.Function;

public class FunctionP {
	
	public static void main(String[] args) {

		Function<Integer, String> f = i->i>100?"High":"Low";
		System.out.println(f.apply(10));
		System.out.println(f.apply(200));

	}
	
	

}
