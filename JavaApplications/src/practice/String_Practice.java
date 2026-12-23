package practice;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class String_Practice {
    public static void main(String[] args) {


        String a = "0123456789";
        String a1 = "987654321";
        String b = "World";
        String c = "World";
        String d = "WorlD";

        System.out.println(a.concat(b));

        System.out.println(a.charAt(4));

        System.out.println(a.length());

        System.out.println(String.format("hi hello value is %s",b));

        System.out.println(a.substring(1));

        System.out.println(a.substring(1,4));

        System.out.println(a.subSequence(1,4));

        System.out.println(a.contains("2"));

        System.out.println(String.join("---",a,b,c,d));

        System.out.println(b.equals(c));

        System.out.println(b==c);
        System.out.println(b.replace("o","O"));

        String e = "LoveMoktail Movie is Myfav Movie in Kannada";

        String[] ea = e.split(" ");
        System.out.println(Arrays.stream(ea).findFirst().get());

        String[] eaa = e.split(" ",3);
        Arrays.stream(eaa).forEach(System.out::println);

        String g= "dear A,Hi Hello A,Hi A";

        System.out.println(g.indexOf("H"));
        System.out.println(g.indexOf("Hi",8));

        int in = 1234;

        String s = String.valueOf(1234);

        char[] L= {'H','E','L','L','O'};
        String chS = String.copyValueOf(L);
        System.out.println(chS.startsWith("H"));
        System.out.println(chS.endsWith("O"));

        String oo = "IAM BAD AT Friday";
        char[] cc = new char[10];
        oo.getChars(4,7,cc, 6);
        System.out.println(cc);
/*

        String stg="Hi Hello Welcome";
        char[] chars = stg.toCharArray();
        for (int i = chars.length-1; i>=0; i--){
            System.out.print(chars[i]);
        }
*/

        String stg = "Hi Hello Welcome";
        String reversed = IntStream.range(0, stg.length()).mapToObj(i -> stg.charAt(stg.length() - 1 - i)).map(String::valueOf)
                .collect(Collectors.joining());
        System.out.println(reversed);

        String su = IntStream.range(0,stg.length()).mapToObj(i->stg.charAt(stg.length()-1-i)).map(String::valueOf).collect(Collectors.joining());
        System.out.println(su);

        String str= "aaabbbaaa";
        String str_reversed = IntStream.range(0,str.length()).mapToObj(i->str.charAt(str.length()-1-i)).map(String::valueOf).collect(Collectors.joining());
        System.out.println(str.equals(str_reversed));

        String anagram_1= "listen" ;
        String anagram_2= "silent";

        long count = IntStream.range(0,anagram_1.length()).filter(i->anagram_2.contains(String.valueOf(anagram_1.charAt(i)))).count();

        if(count==6)
            System.out.println("Palindrome");
        else
            System.out.println("Not palindrome");

        String sp="Hi dear how are you";

        String[] stra = sp.split(" ");
        System.out.println(stra.length-1);


        //find the vowels in the given string
        String inp = "helloa";
        String vowels = "AEIOUaeiou";

        long ll = IntStream.range(0,inp.length()).filter(i->vowels.contains(String.valueOf(inp.charAt(i)))).count();


        String input = "helloa";
        Set<Character> vowelsSet = Stream.of('A', 'E', 'I', 'O', 'U', 'a', 'e', 'i', 'o', 'u')
                .collect(Collectors.toSet());

        input.chars()
                .mapToObj(cd -> (char) cd)
                .filter(vowelsSet::contains)
                .forEach(System.out::println);


        List<Character> list = Stream.of('A', 'E', 'I', 'O', 'U', 'a', 'e', 'i', 'o', 'u').collect(Collectors.toList());
        List<Character> listAlpha = Stream.of('H', 'L','h','l').collect(Collectors.toList());

       List<Character>  ee = inp.chars().mapToObj(i->(char)i).filter(list::contains).collect(Collectors.toList());
        List<Character>  ee2= inp.chars().mapToObj(i->(char)i).filter(listAlpha::contains).collect(Collectors.toList());


        System.out.println(ee2);


        int num = 153;

        int total = IntStream.iterate(num, n -> n > 0, n -> n / 10).map(n -> n % 10).map(i -> i * i * i).sum();

        System.out.println(total);


        System.out.println(IntStream.iterate(153, i-> i>0, i->i/10).map(i->i%10).map(m->m*m*m).sum());
    }
}
