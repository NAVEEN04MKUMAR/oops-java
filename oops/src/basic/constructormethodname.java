package basic;

class Bankkk{
	void interestrate() {
		System.out.println("bank interest rate");
	}
}
class SBII extends Bankkk{
	void interestrate() {//override the method at the parant class method name
		super.interestrate();
		System.out.println("sbi");
	}
}


public class constructormethodname {
	public static void main(String[] args) {
		SBII s=new SBII();
		s.interestrate();
	}
}

//thought process: we have the override the interest rate method  from child class
//if super is present then it call the parant class otherwise child class alone only it will call

