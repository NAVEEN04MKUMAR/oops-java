package basic;

//degree of depandancy depands between the module and class component
//tight coupling:heavily depands on the each other module and class component
//if we change in the one component  hard to change on the other component

//
//class iphone{
//	void charge() {
//		System.out.println("charging Iphone");
//	}
//}
//
//class iphonecharger{
//	iphone phone;
//	iphonecharger(iphone phone){
//		this.phone=phone;
//	}
//	void startcharging() {
//		phone.charge();
//	}
//}
//
//public class coupling {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		iphone mi=new iphone();
//		iphonecharger mc=new iphonecharger(mi);
//		mc.startcharging();
//	}
//}
//this charger work only for the iphone
//if we need a charger for samsung or onelus,we must create the new charger class
//less flexibility and harder to maintain


//degree of depandancy depands between the module and class component
//loose coupling:loosely depands on the each other module and class component
//if we change in the one component  hard to change on the other component
//application:now we can use the universal charger supports all phone
//universal charger for the iphone,samsung,and oneplus

interface Mobile{
	void charge();
}

class iiphone implements Mobile{
	public void charge() {
System.out.println("charging iphone");		
	}
}

class Samsung implements Mobile{
	public void charge() {
System.out.println("charging samsung");		
	}
}

class Oneplus implements Mobile{
	public void charge() {
System.out.println("charging onePlus");		
	}
}

class Universalcharger{
	Mobile phone;
	
	Universalcharger(Mobile phone){
		this.phone=phone;
	}
	void startcharging() {
		phone.charge();
	}
}

public class coupling {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile m1=new iiphone();
		Mobile m2=new Samsung();
		Mobile m3=new Oneplus();
		
		Universalcharger c1=new Universalcharger(m1);
		c1.startcharging();

		Universalcharger c2=new Universalcharger(m2);
		c2.startcharging();
		
		Universalcharger c3=new Universalcharger(m3);
		c3.startcharging();
		
	}
}


