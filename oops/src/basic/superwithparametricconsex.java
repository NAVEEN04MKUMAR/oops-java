package basic;

//parametric constructor
class Animalll{
	Animalll(String name){
		System.out.println("animal "+ name);
	}
}


class Catt extends Animalll{
	Catt(){
		super("Cat");
		System.out.println("cat");
	}
}

public class superwithparametricconsex {
	public static void main(String[] args) {
		Catt c=new Catt();
	}
}
//if parametric constructor then we should call the super 
//child class must explicitly call the  using the super by arguments
//otherwise error will occur

//private constructor is present then we should extend at externally with the another class


