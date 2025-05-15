package basic;

//abstract -core capabilities of all vehicle
//interface is the special capabilities of the vehicle
abstract class Vehiclee{
	String name;
	int speed;
	Vehiclee(String name,int speed){
		this.name=name;
		this.speed=speed;
	}
	void start() {
		System.out.println(name +"is starting");
	}
	void stop() {
		System.out.println(name +"is stoping");
	}
	abstract void move();
}

class Carr extends Vehiclee{
	Carr(String name,int speed){
		super(name,speed);
	}
	
	@Override
	void move(){
		System.out.println("Car");
	}
}



class Plane  extends Vehiclee{
	Plane(String name,int speed){
		super(name,speed);
	}
	@Override
	void move(){
		System.out.println("Plane");
	}
}

//interface
interface flyable{
	void fly();
}
interface swimmable{
	void swim();
}
class Boat implements swimmable{
	@Override
	public void swim() {
		System.out.println("floating");
	}
}

//combination of interface and abstraction
class Seaplane extends Vehiclee implements flyable,swimmable{
	Seaplane(String name, int speed){
		super(name,speed);
	}
	@Override
	void move() {
	System.out.println("moving");
	}	
	@Override
	public void fly() {
	System.out.println("fly");
	}	
	@Override
	public void swim() {
	System.out.println("swim");
    }
   }

public class abstractinterface {
 public static void main(String[] args) {
	Vehiclee c=new Carr("car",90); 
	c.start();
	c.stop();
	c.move();
	
	Vehiclee p=new Plane("plane",900); 
	p.start();
	p.stop();
	p.move();
	
	swimmable b=new Boat();
	b.swim();
	
	Seaplane s=new Seaplane("seap",300);
	s.start();
	s.move();
	s.fly();
	s.swim();
	s.stop();
  }
 }
