package basic;

//child class constructor parant class constructor call pannum
//automatically call the parant constructor even super keyword is not present
//if no argumented constructor then super keyword not required 
//if  argumented constructor then super keyword  required 

class Vehiiiicle {
  Vehiiiicle(){
  System.out.println("vehicle constructor");
}
}

class Caaaarrrr extends Vehiiiicle{
 Caaaarrrr(){
//	 super();//here java will call here implicitly 
		System.out.println("car constructor");
	}
}

public class automaticsuperex {
	public static void main(String[] args) {
		Caaaarrrr m=new Caaaarrrr();
	   }
}
//o/p:private class message
