package basic;

//Cohesion refers to the how focused and related the responsbilities of a module or class are
//high cohesion- class or module performs a single and well defined task

class waiter{
	void takeorder() {
		System.out.println("waiting is taking an order");
	}
}

class chef{
	void cookfood() {
		System.out.println("chef i cooking food");
	}
}

class Server{
	void servfood() {
		System.out.println("srver is serving food");
	}
}

class Cleaner{
	void cleantable() {
		System.out.println("cleaner is cleaning the table");
	}
}
public class cohesion {
	public static void main(String[] args) {
		waiter w=new waiter();
		chef c=new chef();
		Server s=new Server();
		Cleaner cl=new Cleaner();
		w.takeorder();
		c.cookfood();
		s.servfood();
cl.cleantable();		
	}
}
//
////low cohesion- class or module performs a multiple and unrelated task
////low cohesion does everything
//
//class Restaurantservice{
//	void takeorder() {
//		System.out.println("Taking order from customer");
//	}
//	
//	void cookorder() {
//		System.out.println("cooking food");
//	}
//	
//	void servfood() {
//		System.out.println("serving food");
//	}
//	
//	void cleantable() {
//		System.out.println("cleaning table");
//	}
//
//}
//
//public class cohesion {
//	public static void main(String[] args) {
//		Restaurantservice s=new Restaurantservice();
//		s.takeorder();
//		s.cookorder();
//		s.servfood();
//        s.cleantable();
//	}
//}
////o/p:
////above one are the hard to maintain,less reusable
////inefficient too many responsbilities