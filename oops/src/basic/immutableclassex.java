package basic;



//immutable class once created we can't change the value once created
//multiple thread access the value not available 
final class passport{
	private final String passportnumber;
	private final String holdername;
	private final String dateofbirth;
	
	public passport(String passportnumber,String holdername,String dateofbirth) {
     this.passportnumber=passportnumber;
     this.holdername=holdername;
     this.dateofbirth=dateofbirth;
}
	
public String getPassportnumber() {
		return passportnumber;
	}

	public String getHoldername() {
		return holdername;
	}

	public String getDateofbirth() {
		return dateofbirth;
	}


}
public class immutableclassex {
	public static void main(String[] args) {
		passport p=new passport("123","n","10042001");		
		System.out.println(p.getPassportnumber());
		System.out.println(p.getHoldername());
		System.out.println(p.getDateofbirth());
//		p.passportnumber("456");//here class is immutable so we can't change
  }
}
