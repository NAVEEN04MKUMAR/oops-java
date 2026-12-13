package basic;

//for this one engine is the mutuable object then i am trying to the modify with the deep copy it mean 
//then i am get like after modify 500 but copy is chnaged originn 
class Engine{
	
	private int horsepower;
	public Engine(int horsepower) {
   this.horsepower=horsepower;
	}
	public int gethorsepower() {
		return horsepower;
	}
	public void sethorsepower(int horsepower) {
		this.horsepower=horsepower;
	}
}

final class Caaarr {
	private final String model;
	private final Engine engine;
	
	public Caaarr(String model,Engine engine) {
		this.model=model;
		this.engine=new Engine(engine.gethorsepower());//
		//purpose for the above one someone changed the original engine object after the passing to caaarr then car engine unchanged   
	}

	public String getModel() {
		return model;
	}

	public Engine getEngine() {
		return (new Engine(engine.gethorsepower()));//deep copy
		//protect the internal state from being changed by outside code
	}	
}
public class mutableobjectimmutableclass {
	public static void main(String[] args) {
	
		Engine e=new Engine(200);
		Caaarr c=new Caaarr("t",e);
		
		System.out.println("car model"+c.getModel());
		System.out.println("engine horse power"+c.getEngine().gethorsepower());
		
		Engine me=c.getEngine();
		me.sethorsepower(500);
		//c.getEngine().sethorsepower(500);
		
		System.out.println("car model"+c.getEngine().gethorsepower());
		System.out.println("engine horse power"+me.gethorsepower());
		
	}
}
