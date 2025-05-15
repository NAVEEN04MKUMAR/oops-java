package basic;

class Emp{
	String name;
	double salary;
	Emp(String name,double salary){
		this.name=name;
		this.salary=salary;
	}
	@Override
	public String toString() {
		return "Emp [name=" + name + ", salary=" + salary + "]";
	}
}

class Manager extends Emp{
	double bonus;
	Manager(String name,double salary,double bonus){
	super(name,salary);
	this.bonus=bonus;
	}
	@Override
	public String toString() {
		return "Manager [bonus=" + bonus + "]";
	}
}

public class superkeywordex {
	public static void main(String[] args) {
		Manager m=new Manager("n",1,1);
		System.out.println(m);
	}
}


//child class constructor call the parant class constructor  with the super keyword
//then if child class have the tostring then it is override the old one 

//otherwise error will not occur