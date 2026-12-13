package basic;


// we are verify the operator is the check whether an object is an instance of a specific class or its subclass
//application we have to verify the vehicle is the particular  type or not dynamically
//note: it will helpful to handle the runtime exception (e.x) ClassCastException
class Vehicleee{
	void display() {
		System.out.println("Vehicle");
		}
}


class Carrrr extends Vehicleee{
	void car() {
		System.out.println("Car has 4 wheeler");
		}
}


class Bike extends Vehicleee{
	void bike() {
		System.out.println("Bike has 2 wheeler");
		}
}
public class instance {
	public static void main(String[] args) {
		Vehicleee v1=new Carrrr();//car object assigned to the vehicle reference
		Vehicleee v2=new Bike();//bike object assigned to the vehicle reference
		
		if(v1 instanceof Carrrr) {
			System.out.println("v1 is car");
		((Carrrr)v1).car();//downcating to car	
		}
		if(v2 instanceof Bike) {
			System.out.println("v2 is bike");
		((Bike)v2).bike();//downcating to bike
		}
		
		if(v1 instanceof Vehicleee){
			System.out.println("v1 is the vehicle");
		}
		if(v2 instanceof Vehicleee){
			System.out.println("v2 is the vehicle");
		}
	
	}

}

//o/p:
//v1 is car
//Car has 4 wheeler
//v2 is bike
//Bike has 2 wheeler
//v1 is the vehicle
//v2 is the vehicle



