package basic;


//when we declare the value in final we can't modify this one
//e.x:

class Persooon{
	//final-if we make the variable as the final will get the error
      String pancardnumber;
	public Persooon(String pancardnumber) {
		this.pancardnumber=pancardnumber;
	}

	@Override
	public String toString() {
		return "Persooon [pancardnumber=" + pancardnumber + "]";
	}
	
	public void showdetails() {
System.out.println(pancardnumber);
	}
}
public class constructorreturntype {
	public static void main(String[] args) {
	
		Persooon p1=new Persooon("a1");
		p1.showdetails();
		p1.pancardnumber=("e2");
		System.out.println(p1);
	}
}

//when we dont hav ethe final variable that time we we can chnage the pancardnumber
//a1
//Persooon [pancardnumber=e2]
//when we have the final keyword we have this one 
//Exception in thread "main" java.lang.Error: Unresolved compilation problem: 
//The final field Persooon.pancardnumber cannot be assigned
//at oops/basic.constructorreturntype.main(constructorreturntype.java:27)
