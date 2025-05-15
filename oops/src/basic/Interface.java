package basic;
//
////#1-it is represent the when i have the different interface implement into the single one  
//interface paranta{
//	void work(); 
//}
//
//interface parantb{
//	void work();
////	{
////	System.out.println("parant2");
////	} macha it mean it is not allowed in the BEFORE JAVA 8
//}
//
//class Child implements paranta,parantb{
//	public void work() {
//		System.out.println("we have the override the single method name");//here we are override the interface method
//	}
//}
//
//
//public class Interface {
//	public static void main(String[] args) {
//		Child c=new Child();
//		c.work();
//	}
//}

//o/p 
//we have the override the single method name
//*NOTE:
//Before:java8:interface can't have the method bodies
//After:java8:interface can have the method bodies
//interface Paranta {
//    default void work() {  
//        System.out.println("Paranta Work");
//    }
//}



//Note:
//for this one multiple inheritance occur so compilation problem because of the we inherit from the two parant have the same problem 
//class Child extends parant1,parant2{
// public8y static void main(String[] args) {
//	Child o=new Child();	
//	o.work();
//	}
//}


//#2-when i have the multiple method inside the single interface 
interface Vehicle{
	void start();
	void stop();
}

class Car implements Vehicle{
	public void start() {
		System.out.println("start");
	}
	
	public void stop() {
		System.out.println("stop");
	}
}

   public class Interface{
	   public static void main(String[] args) {
		Vehicle v=new Car();
		v.start();
		v.stop();
	   }
   }


//o/p:
//   start
//   stop





