package basic;

import java.util.*;
import java.util.concurrent.*;

class Order implements Comparable<Order>{
	
	String tradeid,stocksymbol;
	int price;
	boolean isbuyorder;
	
	public Order(String tradeid,String stocksymbol,int price,boolean isbuyorder) {
	 this.tradeid=tradeid;
	 this.stocksymbol=stocksymbol;
	 this.price=price;
	 this.isbuyorder=isbuyorder;
	}
	
	public int compareTo(Order o) {
	    return Integer.compare(this.price,o.price);	
	}
	
	public String toString() {
	    return (isbuyorder?"buy":"sell")+" "+ stocksymbol+"@"+price;
	}
}

class Orderbook{
	private BlockingQueue<Order> b=new PriorityBlockingQueue<>(10,(o1,o2)->Integer.compare(o2.price,o1.price));
	private BlockingQueue<Order> s=new PriorityBlockingQueue<>(10,Comparator.comparingInt(o->o.price));
	
	public void addorder(Order order) {
		if(order.isbuyorder) b.add(order);
		else s.add(order);
	}
	
	public void processorders(){
		while(!b.isEmpty()&&!s.isEmpty()) {
			Order bb=b.peek();
			Order ss=s.peek();
					
			if(bb.price>=ss.price) {
				System.out.println("matched"+b.poll()+"<-->"+s.poll());
			}else {
				break;
			}
		}
	}
}

class Stockpriceupdater implements Runnable{
	private final Random r=new Random();
	
	public void run() {
	while(true) {
		int p=100+r.nextInt(50);
		System.out.println("updated stock price-$"+p);
		try {Thread.sleep(50000);}
		catch (InterruptedException e) { e.printStackTrace();}
     	}
	}
}



public class stockmarket {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Orderbook o=new Orderbook();
		Stockpriceupdater p=new Stockpriceupdater();
		
		new Thread(p).start();
		
		o.addorder(new Order("t1","a",150,true));
		o.addorder(new Order("t2","a",50,false));
		
		o.addorder(new Order("t3","a",150,true));
		o.addorder(new Order("t4","a",1500,false));
		
		while(true) {
			o.processorders();
			try {Thread.sleep(50000);}
			catch (InterruptedException e) { e.printStackTrace();}
		}
	}
}












