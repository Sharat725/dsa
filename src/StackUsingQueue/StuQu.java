package StackUsingQueue;

import java.util.LinkedList;
import java.util.Queue;

public class StuQu {
	Queue<Integer> q1=new LinkedList<Integer>();
	Queue<Integer> q2=new LinkedList<Integer>();
	
	void push(int val) {
		while(!q1.isEmpty()) {
			q2.add(q1.poll());
		}
		q1.add(val);
		while(!q2.isEmpty()) {
			q1.add(q2.poll());
		}
	}
	
	void peek() {
		if(q1.isEmpty()) {
			System.out.println("There is no elements");
			return;
		}
		System.out.println(q1.peek());
	}
	
	void diaplay() {
		System.out.println("============================");
		for(int x:q1) {
			System.out.print(x+" ");
		}
		System.out.println("\n============================");
	}
	
	void pop() {
		if(q1.isEmpty()) {
			System.out.println("There is no elements");
		}
		System.out.println(q1.poll());
	}
	public static void main(String[] args) {
		StuQu st=new StuQu();
		st.push(10);st.push(20);st.push(30);
		st.push(40);st.push(50);st.push(60);
		st.diaplay();
//		st.peek();
		st.pop();st.pop();
		st.diaplay();
	}
}
