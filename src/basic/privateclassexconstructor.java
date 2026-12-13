package basic;

//
////note:when we trying to extend the non static inner class easily we should use the static in the outer class simply  
//class Outerclass{
//	static class Privateclass{
//		void showmessage() {
//			System.out.println("private class message");
//		}
//	}
//}
////non static inner class from outside its outer class
////that is not allowed  directly because of the non-static inner class require an instance of the outer class to exist
//class Childclass extends Outerclass.Privateclass{
//	void display() {
//		System.out.println("extend private class");
//	}
//}
//
//
//public class privateclassexconstructor {
//  public static void main(String[] args) {
//	  Childclass c=new Childclass();
//	  c.display();
//	  c.showmessage();
//  }
//}
//
//
//o/p:
//extend private class
//private class message



//note:when we trying to extend the non static inner class  we should use the instance of the method  
class Outerclass{
	 class Privateclass{
		void showmessage() {
			System.out.println("private class message");
		}
	}
}

public class privateclassexconstructor {
public static void main(String[] args) {
	 Outerclass c=new Outerclass();
	 Outerclass.Privateclass o=c.new Privateclass();
	  o.showmessage();
 }
}
//o/p:
//private class message



