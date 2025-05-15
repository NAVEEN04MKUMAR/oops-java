package basic;

//multiple interpetation for the same thing lead to confusion or unexpected results
//where the for the emp give the two diff task assign to the single emp


interface ManagerA{
	default void task() {
		System.out.println("complete project by the friday");
	}
}



interface ManagerB{
	default void task() {
		System.out.println("delay the project by the friday");
	}
}

class Employee implements ManagerA,ManagerB{
	public void task() {
		ManagerA.super.task();//complete project by the friday
		ManagerB.super.task();//delay the project by the friday
	}
}

public class Ambiguityex {

	public static void main(String[] args) {
		Employee e=new Employee();
		e.task();
	}
}
