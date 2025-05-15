package basic;

//final reference variable can't be reassigned 
//but we can change the inter state of this one
class Caaaarrr{
	String model;
	
	Caaaarrr(String model){
		this.model=model;
	}

	@Override
	public String toString() {
		return "Caaaarrr [model=" + model + "]";
	}
	
}
public class finalobjectex { 
	public static void main(String[] args) {
	
		final Caaaarrr c=new Caaaarrr("f");
		System.out.println(c);
		c.model="tesla";//internal structure we can change
		System.out.println(c.model);
		
		Caaaarrr cc= new Caaaarrr("B");
		System.out.println(cc);
	}
}

//when we don't have the final in the object
//Caaaarrr [model=f]
//tesla

//when we have the final in the object



