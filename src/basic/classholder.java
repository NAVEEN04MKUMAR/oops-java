package basic;

//public class classholder {
//}

class classholde {
	String name;
	int age;
	
	public classholde(String name,int age) {
           this.name=name;
           this.age=age;
	}
}
public class classholder{
	public static void main(String[] args) {
		classholde u=new classholde("naveen kumar",21);
		classholde uu=new classholde("naveen kumar",22);
		classholde uuu=new classholde("naveen kumar",23);
		classholde uuuu=new classholde("naveen kumar",24);
        classholde uuuuu=new classholde("naveen kumar",25);
		
		System.out.println("username "+u.name);
		System.out.println("userage "+u.age);
		
		System.out.println("username "+uu.name);
		System.out.println("userage "+uu.age);
		
		System.out.println("username "+uuu.name);
		System.out.println("userage "+uuu.age);
		
		System.out.println("username "+uuuu.name);
		System.out.println("userage "+uuuu.age);
		
		System.out.println("username "+uuuuu.name);
		System.out.println("userage "+uuuuu.age);
		
	}
}
