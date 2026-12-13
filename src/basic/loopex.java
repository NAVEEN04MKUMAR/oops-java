package basic;


//
////using count print 10 times using the count
//public class loopex {
//	static void printmessage(int count) {
//		if(count==0) {
//			return;
//		}
//		System.out.println("awesome");
//		printmessage(count-1);
//	}
//  public static void main(String[] args) {
//	  printmessage(10);
//  }
//}

//o/p:
//awesome
//awesome
//awesome
//awesome
//awesome
//awesome
//awesome
//awesome
//awesome
//awesome
//we print them into 10 times


//
//
////using count print 10 times using the while
//public class loopex {
//public static void main(String[] args) {
//	  int i=10;
//	  while(i-->0) {
//		  System.out.println(i);
//   }
//  }
//}
////using the while  print 10 times
////9
////8
////7
////6
////5
////4
////3
////2
////1
////0



//
////using count print 10 times using the while
//public class loopex {
//public static void main(String[] args) {
//	  int i=10;
//	  do {
//		  System.out.println("m");
//		  i--;
//	  }
//	  while(i>0);
//}
//}
////using the while  print 10 times
////m
////m
////m
////m
////m
////m
////m
////m
////m
////m





//for loop without any condition
//public class loopex {
//public static void main(String[] args) {
//	  int i=1;
//	 for(;;) {
//		 System.out.println("m "+i);
//		 if(i==10) {
//			 break;
//		 }
//		 i++;
//	 }
//}
//}

//m 1
//m 2
//m 3
//m 4
//m 5
//m 6
//m 7
//m 8
//m 9
//m 10

//
////infiite print with the syso
//public class loopex {
//public static void main(String[] args) {
//	  int i=1;
//	 for(;;) {
//		 System.out.println("m ");
//	 }
//}
//}
//RUN FOREVER

//
//public class loopex{
//	public static void main(String[] args) {
//		while(true) {
//			System.out.println("m");
//		}		
//	}
//}
//
////RUN FOREVER


public class loopex{
	static void repeat() {
		System.out.println("maa");
		repeat();
	}
	public static void main(String[] args) {
		repeat();		
	}
}

//RUN FOREVER