package com.tutorial;

//MethodOverring is also know as Run-time polymorphism or Dynamic Polymorphism or Late Polymorphism
//Object is decided by the JVM not compiler so it's called as runtime polymorphism.
/*
✅ Method Overriding (Run-time Polymorphism)
📌 Rules
Same method name
Same parameter list
IS-A relationship (inheritance required)
Return type must be same or covariant
Access modifier cannot be more restrictive
Cannot override final, static, private
Method must not throw broader checked exception
Resolved at runtime
*/

class DemoMP{
	public void show() {
		System.out.println("in method-1 ");
	}
}

class DemoKP extends DemoMP{
	public void show() {
		System.out.println("in  method-2 ");
	}
}


public class MethidOverriding {

	public static void main(String[] args) {
		DemoMP p =new DemoMP();  //in  method-1
		p.show();
		
		DemoKP c =new DemoKP();  //in  method-2
		c.show();
		
		DemoMP p1=new DemoKP();     //in  method-2
		p1.show();      ///Object is child class so Print statement will be executed from DemoKP

	}

}
