package opencloseprinciple;


//open for extension: we can add fnctionality
//closed for modification:we dont have to touch the exisiting code
 interface Notification{
	void send(String message);
}
 
class EmailNotification implements Notification{
	public void send(String message) {
		System.out.println("send email:"+message);
	}
};


 class SmsNotification implements Notification{
	public void send(String message) {
		System.out.println("send sms:"+message);
	}
};


class WhatsappNotification implements Notification{
	public void send(String message) {
		System.out.println("send whatsapp:"+message);
	}
};


class NotificationService{
	public void notifyuser(Notification n,String m) {
		n.send(m);
	}
}


public class opencloseprinciple {
	public static void main(String[] args) {
		NotificationService s=new NotificationService();
		
		s.notifyuser(new EmailNotification(), "oops");
		s.notifyuser(new SmsNotification(), "sms");
		s.notifyuser(new SmsNotification(), "whatsapp timing");
		
	}
	
}


//Note:inner class either be static or non sttatic
//Note:one java file onl onr public class is allowed or the put the separate class
