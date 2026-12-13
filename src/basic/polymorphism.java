package basic;


//binding:linking a method call with the actual method implementation
//static binding:early binding-compile time
//no override 
//example :pin correct enter panroma illa ya u pakkanum
//
//class Atm{
//	void checkbalance() {
//		System.out.println("c");
//	}
//}
//
//public class polymorphism {
//	public static void main(String[] args) {
//		Atm a=new Atm();
//		a.checkbalance();
//	}
//}
//

//dynamic binding:late binding-run time
class Payment{
	void pay() {
		System.out.println("p");
	}
}

class Creditcard extends Payment{
	void pay() {
		System.out.println("C");
	}
}

class Upi extends Payment{
	void pay() {
		System.out.println("U");
	}
}

public class polymorphism {
	public static void main(String[] args) {
		Payment p;
		p=new Creditcard();
		p.pay();
		
		p=new Upi();
		p.pay();
	}
}

//ex when we click the pay button  we get the credit card,upi,paypol 
//method selection happened at run time (not compile time)
//ovrride involved
//high flexible