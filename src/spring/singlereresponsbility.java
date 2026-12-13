package spring;

import java.util.Scanner;

//if we handle the input,calculate grade and the print out
//are the single class it is problem then it mean i have to have the each proess in single class
//single class single task
//srp-single responsibility principle

public class singlereresponsbility {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		
		System.out.println("enter student name");
		String n=s.nextLine();
		
		System.out.println("enter student marks");
		int m=s.nextInt();
		
		
		Student ss=new Student(n,
				m);
		//Gradecalculator c=new Gradecalculator();
		Reportprinter r=new Reportprinter();
		
		String g=Gradecalculator.calculategrade(ss);
		r.printreport(ss,g);
		
	}
}
