package queue;

import java.util.LinkedList;
import java.util.Queue;

class Order{
	int id;
	String item;
	public Order(int id,String item) {
		this.id=id;
		this.item=item;
	}
}

class Restaurant{
	Queue<Order> q=new LinkedList<Order>();
	
	void placeOrder(Order o) {
		q.add(o);
		System.out.println("The order"+o.id+ "is placed");
	}
	
	void display() {
		System.out.println("----------Display-----------");
		for(Order order:q) {
			System.out.println(order.id+" "+order.item);
		}
		System.out.println("----------------------------");
	}
	
	void prepareOrder() throws InterruptedException {
		while(!q.isEmpty()) {
			Order current=q.peek();
			System.out.println("The current order is"+current.id);
			int time=prepareTime(current.item);
			for(int i=time;i>1;i--) {
				System.out.println("preparing..... in"+i+"min");
				Thread.sleep(1000);
			}
			System.out.println("The order"+current.id+"is ready");
			q.poll();
			display();
		}
	}
	
	int prepareTime(String item) {
		switch(item.toLowerCase()) {
		case "dessert":
			return 10;
			
		case "burger":
			return 8;
			
		case "fries":
			return 5;
			
		case "pizza":
			return 9;
			
		default:
			return 5;	
			
		}
	}
}
public class QueueRealWorld {
	public static void main(String[] args) throws InterruptedException {
		Restaurant r=new Restaurant();
		r.placeOrder(new Order(1002, "Burger"));
		r.placeOrder(new Order(1003, "Pizza"));
		r.placeOrder(new Order(1004, "Fries"));
		r.placeOrder(new Order(1005, "Desert"));
		r.display();
		r.prepareOrder();
	}
}
