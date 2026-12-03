package QueueUsingStack;

import java.util.Stack;

public class QuuSt {
	Stack<String> s1=new Stack<String>();
	Stack<String> s2=new Stack<String>();
	 void enqueue(String v) {
		 while(!s1.isEmpty()) {
			 s2.push(s1.pop());
		 }
		 s1.push(v);
		 while(!s2.isEmpty()) {
			 s1.push(s2.pop());
		 }
	 }
	 
	 void peek() {
		 if(s1.isEmpty()) {
			 System.out.println("There is no elementt");
			 return;
		 }
		 System.out.println(s1.peek());
	 }
	 
	 void disp() {
		 System.out.println("==========================");
		 for(String x:s1) {
			 System.out.print(x+" ");
		 }
		 System.out.println("\n========================");
	 }
	 
	 void dequeue() {
		 if(s1.isEmpty()) {
			 System.out.println("There is no element");
			 return;
		 }
		 System.out.println(s1.pop());
	 }
	 
	public static void main(String[] args) {
		QuuSt qu=new QuuSt();
		qu.enqueue("a");qu.enqueue("b");qu.enqueue("c");
		qu.enqueue("d");qu.enqueue("e");qu.enqueue("f");
		qu.disp();
//		qu.peek();
		qu.dequeue();qu.dequeue();
		qu.disp();
		
		
}
}
