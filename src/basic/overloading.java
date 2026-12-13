package basic;

//overloading it is same method name
//1) it can be different parameter
//
//class Calculator{
//	int add(int a,int b) {
//		return a+b;
//	}
//	int add(int a,int b,int c) {
//		return a+b+c;
//	}
//	int add(int a,int b,int c,int d) {
//		return a+b+c+d;
//	}
//	int add(int a,int b,int c,int d,int e) {
//		return a+b+c+d+e;
//	}
//}
//public class overloading {
//	public static void main(String[] args) {
//		Calculator c=new Calculator();
//		c.add(2,3);
//		c.add(2,3);	
//		System.out.println(c.add(2, 3));
//		System.out.println(c.add(2, 3, 4));
//		System.out.println(c.add(2, 3, 4, 5));
//		System.out.println(c.add(2, 3, 4, 5, 6));
//	}
//}

//2-different types of parameter:

//
//class Printer{
//	void print(int value) {
//		System.out.println("i");
//	}
//	void print(String value) {
//		System.out.println("s");
//	}
//}
//
//public class overloading{
//	public static void main(String[] args){
//		Printer p=new Printer();
//		p.print(10);
//		p.print(20);
//		p.print(30);
//		p.print(40);
//		p.print("a");
//		p.print("b");
//		p.print("c");
//		p.print("d");
//
//System.out.println(p.print("d"));
//System.out.println(p.print(40));
//	}
//}
//
//o/p:
//i
//i
//i
//i
//s
//s
//s
//s

//3-different order of parameter
class Printer{
	void print(int value1,String value2) {
		System.out.println("i-s");
	}
	void print(String value2,int value1) {
		System.out.println("s-i");
	}
}

public class overloading{
	public static void main(String[] args){
		Printer p=new Printer();
		p.print(10,"a");
	    p.print(20,"b");
		p.print(30,"c");
		p.print(40,"d");
		p.print("a",10);
		p.print("b",20);
		p.print("c",30);
		p.print("d",40);
	}
}

//o.p:
//i-s
//i-s
//i-s
//i-s
//s-i
//s-i
//s-i
//s-i