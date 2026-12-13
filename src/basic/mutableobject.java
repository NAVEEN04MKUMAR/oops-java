package basic;

class Bankacc{

	
	private double balance;
	public Bankacc(double balance) {
		this.balance=balance;
	}
	
	public void deposit(double amount) {
		balance+=amount;
	}
	public void withdraw(double amount) {
		if(amount<=balance) {
			balance-=amount;	
		}else {
			System.out.println("insuffient balance");
		}		
	}
	
	public double getbalance() {
		return balance;
	}
}

public class mutableobject {
	public static void main(String[] args) {
Bankacc a=new Bankacc(1000);
a.deposit(5000);
a.withdraw(50000);
System.out.println(a.getbalance());
	}
}
//mutable object it is represent that it will change when ever we modify the value 
//what it is represent is that whose state(data/fields) can be changed after created
//here a is modified