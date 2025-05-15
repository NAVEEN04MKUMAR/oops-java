package basic;

//#1-default constructor it mean we will if we are not defined the explicitely then java automatically provide the value
//no argumented constructor:



//class Personn{
//	String name;
//	int age;
//	
//}
//public class constructorex {
//	public static void main(String[] args) {
//		Personn p=new Personn();
//		p.name="naveen";
//        p.age=24;		
//		System.out.println(p.name);
//		System.out.println(p.age);
//	}
//}




//o/p:
//null
//0

//o/p:
//naveen
//24	
//we are get this one if we are not provide the any intentional value


//#2 parameter constructor:
//we initialis the specfied value
class Personn{
	String name;
	int age;
	Personn(String name,int age){
		this.name=name;
		this.age=age;
	}
	Personn(Personn s){
		name=s.name;
		age=s.age;
	}
	void display() {
		System.out.println("name:" + name);
		System.out.println("age" + age);
	}
}
public class constructorex {
	public static void main(String[] args) {
		Personn p=new Personn("naveen",24);
		Personn pp=new Personn(p);
//		p.name="naveen";
//        p.age=24;		
		p.display();
		pp.display();
	System.out.println(p.name);
	System.out.println(p.age);
	}
}

