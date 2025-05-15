package basic;

//upcasting it is represent the pass the parant class object into the child class 
class Animal{
	void eat() {
		System.out.println("eat-general");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println(" dog-barking");
	}
}

class Cat extends Animal{
	void meow() {
		System.out.println(" cat-meowing");
	}
}


class Lion extends Animal{
	void karj() {
		System.out.println(" lion-k");
	}
}

public class upcasting {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog dog=new Dog();
        Animal d=dog;//pass to parant from child class
        d.eat();
        
        Cat cat=new Cat(); 
        Animal c=cat;//pass to parant from child class
        c.eat();
        
        Lion lion=new Lion(); 
        Animal l=lion;//pass to parant from child class
        l.eat();
	}

}
