package spring;

public class Gradecalculator {

	public static String calculategrade(Student student) {
		int m=student.getMarks();
		if(m>=90) return "A";
		else if(m>=75) return "B";
		else if(m>=60) return "C";
		else return "F";
		
	}
}
