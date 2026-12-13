package basic;
//parant class constructor calls first before the child class constructor call
//parant class constructor will call the explicitly or the implicitly
//it ensures that all parant class properties and properties initialised before using them in the child
class Father{
	Father(){
		System.out.println("father wakeup early at 5 am");
	}
}

class Son extends Father{	
	Son(){
		super();//call the parant constructor
		System.out.println("son plays video game at night");
	}
}
public class superclassconstructorex {
    public static void main(String[] args) {
    	Son m=new Son();
    }
}
//father wakeup early at 5 am
//son plays video game at night
