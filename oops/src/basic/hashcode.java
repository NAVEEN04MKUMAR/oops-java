package basic;

class Student{
	int id;
	
	Student(int id){
		this.id=id;
	}
	
	
	//if we override then same vale different object get the same hashcode
	@Override
	public int hashCode() {
		return id;//generate based on the id
	}
	
}

public class hashcode {

	public static void main(String[] args) {
		
		
		//3-same value different object then if override get the same hashcode 
		//with override
		Student str1=new Student(1);
		Student str2=new Student(1);
		
		System.out.println(str1.hashCode());
		System.out.println(str2.hashCode());
		//1
		//1
		
	}

}



////1-if 2nd string are refer the 1st object then hash code generate the same 
//		String str1="macha";
//		String str2=str1;//here str2 points to string 1
//		
//		System.out.println(str1.hashCode());
//		System.out.println(str2.hashCode());//
//		//103651976 -str1
//		//103651976 -str2

////2-same value different object then get the different hashcode 
////without override
//Student str1=new Student(1);
//Student str2=new Student(1);
//
//System.out.println(str1.hashCode());
//System.out.println(str2.hashCode());
////1199823423
////932172204