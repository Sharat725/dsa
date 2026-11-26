package queue;

public class QueueArray {
	int[] queue;
	int toq,boq;
	
	public QueueArray(int size) {
		queue=new int[size];
		toq=boq=-1;
	}
	
	public boolean isFull() {
		return toq==queue.length-1;
	}
	
	public boolean isEmpty() {
		return toq==-1 || boq==queue.length;
	}
	
	public void enqueue(int v) {
		if(isFull()) {
			System.out.println("The Queue is Full");
		}else if (boq==-1) {
			boq++;
			queue[++toq]=v;
			System.out.println("The value"+v+"is inserted");
		}else {
			queue[++toq]=v;
			System.out.println("The value"+v+"got inserted");
		}
	}
	
	public void dequeue() {
		if(isEmpty()) {
			System.out.println("The Queue is Empty");
		}else {
			int v=queue[boq];
			boq++;
			System.out.println("The value"+v+"is removed");
		}
		if(boq>toq) {
			boq=toq=-1;
		}
	}
	
	public void peek() {
		if(isEmpty()) {
			System.out.println("The queue is Empty");
		}else {
			System.out.println("The value is"+queue[boq]);
		}
	}
	
	public void delete() {
		queue=null;
		System.out.println("The queue is deleted");
	}
	
	public static void main(String[] args) {
		QueueArray q=new QueueArray(5);
		System.out.println(q.isEmpty());
		System.out.println(q.isFull());
		q.enqueue(10);q.enqueue(20);q.enqueue(30);
		q.enqueue(40);q.enqueue(50);q.enqueue(60);
		q.peek();
		q.dequeue();
		q.peek();
		q.delete();
	}
}
