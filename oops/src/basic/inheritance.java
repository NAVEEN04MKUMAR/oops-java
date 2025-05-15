package basic;

//types of inheritance:
//a)single inheritance-inherit the properties from parant to child single time
//b)multilevel:inherit the properties from parant to child then child to child etc
//c)hierarchical inheritance-inherit the properties from parant to child multiple time
class Parant{
//	int a;
	void display() {
		System.out.println("parant");
	}
}

class Child1 extends Parant{
	void show() {
		System.out.println("child");
	}
}

class Child2 extends Parant{
	void show2() {
		System.out.println("child2");
	}
}

class Child3 extends Parant{
	void show3() {
		System.out.println("child3");
	}
}


//child class acquire the properties of parant behavior
public class inheritance {
	public static void main(String[] args) {
Child1 c=new Child1();
c.display();
c.show();

Child2 c2=new Child2();
c2.display();
c2.show2();


Child3 c3=new Child3();
c3.display();
c3.show3();
	}
}

//o/p:
//parant
//child
//parant
//child2
//parant
//child3