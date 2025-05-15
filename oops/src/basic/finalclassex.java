package basic;

// to make a final class will get the error
//final
 class RBI{
	public void printrules() {
		System.out.println("rbi");
	}
}

class SBI extends RBI{
	public void printrules() {
		System.out.println("sbi rules");
	}
}

public class finalclassex {
 public static void main(String[] args) {
   RBI r=new RBI();
   r.printrules();
   
   SBI s=new SBI();
   s.printrules();
    }
   }

//when we dont have the final we have this one
//o/p:rbi
//sbi rules


//when we have the final inclass we get the o/p 
//rbi
//Exception in thread "main" java.lang.Error: Unresolved compilation problem: 
//	The type SBI cannot subclass the final class RBI
//
//	at oops/basic.SBI.<init>(finalclassex.java:11)
//	at oops/basic.finalclassex.main(finalclassex.java:22)
