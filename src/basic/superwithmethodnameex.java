package basic;


//override the parant methodname with the super
class Bankk{
	void interestrate() {
		System.out.println("bank with interest rate 5% ");
	}
}
class SBIII extends Bankk{
	void interestrate() {
		super.interestrate();
		System.out.println("sbi bank with interest rate 5% ");	
	}	
}
public class superwithmethodnameex {
	public static void main(String[] args) {
	
		SBIII s=new SBIII();
		s.interestrate();
	}
}

//bank with interest rate 5% 
//sbi bank with interest rate 5% 

//we are doing here was the method overriding and calling super method