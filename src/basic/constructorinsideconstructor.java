package basic;
//composition class contain the another class field
//constructor injection -required object pass through  the constructor
//constructor based injection
//other class instance passed into the often through the constructor
//we are passing the one class to another class implement we insert
class Engiiine {
	String type;
	public Engiiine(String type) {
		this.type=type;
	}
	public void start() {
		System.out.println(" engine "+ type +" is start ");
	}
}


//inject engine into the car
class Caaarrr{
	
	String model;
	Engiiine engine;
	public Caaarrr(String model,Engiiine engine) {
		
		this.model=model;
		this.engine=engine;
	}
	
	public void drive() {
		System.out.println("car"+ model +"is ready to drive ");
		engine.start();//engine behavior reused here
	}
}
public class constructorinsideconstructor {
	public static void main(String[] args) {
	
		Engiiine e=new Engiiine("v8");
		Caaarrr m=new Caaarrr("ford",e);
		m.drive();
	}
}
//above one we did the pass the one class constructor to the another class
