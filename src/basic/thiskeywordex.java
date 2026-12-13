package basic;


//#1 calling current object variable
//challange:when we have the local and instance variale irukku  what will happened
//when we using the this keyword current object access pannalam
//class Coffee {
//	
//	int sugerlevel;
//	
//	Coffee(int sugarlevel){
//		this.sugerlevel=sugarlevel;
//	}
// void sugerlevel() {
//	 System.out.println("sugarlevel" + sugerlevel);
// }
//}
//
//public class thiskeywordex {
//	public static void main(String[] args) {
//		Coffee m=new Coffee(2);
//		m.sugerlevel();
//	}
//}
//

//#2 calling the another constructor in same class
//
//
//class Carrr{	
//	String brand;
//	int year;
//	
//	Carrr(){//we call to parameterised constructor
//		this("toyoto",2024);
//		System.out.println("default car created");
//		}
//	
//	Carrr(String brand,int year){//parameterised constructor
//		this.brand=brand;
//		this.year=year;
//	}
//	void showdetails() {
//		System.out.println("b "+ brand +" year "+year);
//	}
//}
//
//public class thiskeywordex{
//	public static void main(String[] args) {
//		Carrr d=new Carrr();
//		d.showdetails();
//	}
//}
////here we call the parameterized constructor from the default constructor
//

//#3 pass the current object to another class

class Patient {	
	String name;
	Patient (String name){
		this.name=name;
	}
	void visitdoctor(Doctor doc) {
		doc.checkup(this);//passing the current object to doctor
	}
}
class Doctor{
	void checkup(Patient p) {
		System.out.println("Doctor is checking "+p.name);
	}
}

public class thiskeywordex{
	public static void main(String[] args) {
		Patient p1=new Patient("arun");
		Doctor d=new Doctor();
		p1.visitdoctor(d);
	}
}







