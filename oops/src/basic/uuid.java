package basic;

import java.util.UUID;

public class uuid {
	
	public static String generateMeetingId() {
		return UUID.randomUUID().toString();
	}
   public static void main(String[] args) {
	   System.out.println("our secure meeting link:"+generateMeetingId());
   }
}
