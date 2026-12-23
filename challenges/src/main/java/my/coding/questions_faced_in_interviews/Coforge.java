package my.coding.questions_faced_in_interviews;

public class Coforge {

    public static void main(String[] args) {
        m1();
    }
/*
Q. How are hashCode() and equals() related?

1️⃣ Contract between equals() and hashCode()
Java defines a strict contract:

If two objects are equal using equals(),
➜ they must return the same hashCode().

If two objects have the same hashCode,
➜ they may or may not be equal (collision is allowed).

If objects are not equal,
➜ their hashCodes can be same or different (preferably different).

*/

    static void m1(){
        Emp e1 = new Emp(101,"Ram");
        Emp e2 = new Emp(101,"Ram");

        System.out.println(e1);
        System.out.println(e2);
        System.out.println( e1.equals(e2) ); // false, Object.equals checks reference comparison

        String s1 = new String("Ram");
        String s2 = new String("Ram");
        System.out.println(s1.equals(s2)); // true String.equals checks content comparison

        String s3 = "Sam";
        String s4 = "Sam";
         //  ==  always check the reference comparison
        System.out.println(s3.hashCode() +" "+s4.hashCode()); // 81918--81918
        System.out.println(s1.hashCode()+"--"+s2.hashCode()); // 1706234378 -- 1867750575
        System.out.println(s3 == s4); // true, JVM checks String Constant Pool (SCP) -->"Sam" already exists → reuse it -->Both s3 and s4 point to same memory location
        System.out.println(s1 == s2); // false, "Ram" literal is created/checked in String Pool --> new String("Ram") FORCES a new object in Heap --> Each new creates a different object


        System.out.println(e1.hashCode() +" -- "+e2.hashCode());

        //  Golden Rule 🎯
        //  Equal objects must have equal hashCodes, but equal hashCodes do not guarantee equal objects(may be equal or no equal).

        String s11 = "FB";
        String s22 = "Ea";

        System.out.println(s11.hashCode()); // same
        System.out.println(s22.hashCode()); // same
        System.out.println(s11.equals(s22)); // false, content comparison


        String sj1 = "Janu";
        String sj2 = new String("Janu");

        System.out.println(sj1.hashCode() +" -- "+ sj2.hashCode()); // same, sj1 created obj in SCP, sj2 another obj in heap how both generated same hashcode
        // 👉 hashCode() is NOT about object creation (new)
        // 👉 hashCode() is about object content, IF the class overrides it
        // hashcode method is overridden in string class like below
        // public int hashCode() {
        //    int h = 0;
        //    for (char c : value) {
        //        h = 31 * h + c;
        //    }
        //    return h;
        //} "Janu" → J a n u → same calculation → same hashCode
        System.out.println(s1.equals(s2));// true, content comparison

        // Object.hashCode() generates hashcode based on memory address
        // String.hashCode() generates hashcode based on its content

        Employee ee1 = new Employee(1,"Teja");
        Employee ee2 = new Employee(1,"Puja");

        System.out.println("ee1,ee2 hashCodes : "+ee1.hashCode()+" "+ee2.hashCode()); // 1 1
        System.out.println("ee1,ee2 references : "+ee1+" "+ee2); // same : Employee@1 Employee@1
        System.out.println(ee1.equals(ee2)); // true
        // here both are different objects so Employee class shouldn't return id, if that case no need to override hashCode()





    }
}