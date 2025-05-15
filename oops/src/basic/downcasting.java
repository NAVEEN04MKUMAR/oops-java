package basic;

class Anima{
	void eat(){
		System.out.println("eat-general");
	}
}

class Do extends Anima{
	void doo(){
		System.out.println("dog-barking");
	}
}

class puppy  extends Anima{
	void pupp() {
		System.out.println("puppy-b");
	}
}


public class downcasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Anima aa=new Do();
		Anima aaa=new puppy();
        
		
		
        if(aa instanceof Do) {
        	Do d= (Do)aa;//pass from parant to child class
            d.doo();
             	
        }else {
        	System.out.println("invalid");
        }
        
        if(aaa instanceof puppy) {
        	puppy d= (puppy)aaa;//pass from parant to child class
            d.pupp();
             	
        }else {
        	System.out.println("invalid");
        }
       

	}

}
//if we do without the instaceof it will come
//Exception in thread "main" java.lang.ClassCastException: class basic.Anima cannot be cast to class basic.Do (basic.Anima and basic.Do are in module oops of loader 'app')
//at oops/basic.downcasting.main(downcasting.java:28)
