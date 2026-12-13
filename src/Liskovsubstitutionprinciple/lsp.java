package Liskovsubstitutionprinciple;

//#1 example
////why osp:
//class Bird {
//	public void fly() {
//		System.out.println("birds are flying");
//    }
//}
//
//class Sparrow extends Bird{}
//
//class Ostrich extends Bird{
//	@Override
//	public void fly() {
//		throw 
//		new UnsupportedOperationException("ostrich can't fly");
//	}
//}
//problem:for the bird it can't fly ostritch it can't fly

//osp:object of a superclass should be replaceable with the objects of its subclasses without affecting the correctness of the program
//





//
interface Bird{
	void eat();
}

interface Flyingbird extends Bird{
	void fly();
}

class Sparrow implements Flyingbird{
	public void fly() {
		System.out.println("s fly");
	}
	public void eat() {
		System.out.println("s eacts");
	}
}
//
class Ostrich implements Bird{
	public void eat() {
		System.out.println("o eats");
	}
}

public class lsp{
	
	public static void letbirdeat(Bird bird) {
		bird.eat();
	}
	public static void letbirdfly(Flyingbird bird) {
		bird.fly();
	}
	
	
	public static void main(String[] args) {
		Bird o=new Ostrich();
		Flyingbird s=new Sparrow();
		
		letbirdeat(o);
		letbirdeat(s);
		
		letbirdfly(s);
	//	letbirdfly(o);//for the let ostrich can't fly so it thow the compile error
		
		
	}
	
}


////above one was the we can separate the flying and non-flying caagories separately
////sparrow when flying expected
////ostrich when ever the non flying expected
//


//#2 example:
//
//class Vehicle{
//	void startengine() {
//		
//	}
//}
//class Car extends Vehicle{}
//class Bike extends Vehicle{}
//class Bicycle extends Vehicle{
//	void startengine() {
//		throw new UnsupportedOperationException("bicycle donthave the engine");
//   }
//}
	
//above one break the lsp rules
//solution:
//interface Vehicle{
//	void ride();	
//}
//
//interface EngineVehicle extends Vehicle{
//	void startengine();	
//}

