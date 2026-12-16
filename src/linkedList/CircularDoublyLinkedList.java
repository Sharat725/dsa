package linkedList;

class Node3{
	int data;
	Node3 prev,next;
}

class CDLL{
	Node3 head,tail;
	int size;
	
	//creation
	void creation(int v) {
		Node3 n=new Node3();
		n.data=v;
		n.prev=n.next=n;
		head=tail=n;
		size=1;
	}
	
	//insertion
	void insert(int loc,int v) {
		if(head==null) {
			creation(v);
			return;
		}
		Node3 n1=new Node3();
		n1.data=v;
		
		//insertion at first
		if(loc==0) {
			n1.next=head;
			n1.prev=tail;
			head=head.prev=n1;
			tail.next=n1;
		}
		
		//insert at last
		else if(loc>=size) {
			n1.next=head;
			n1.prev=tail;
			tail=tail.next=n1;
			head.prev=tail;
		}
		
		//insert at middle
		else {
			Node3 temp=head;
			for(int i=0;i<loc-1;i++) {
				temp=temp.next;
			}
			n1.next=temp.next;
			n1.prev=temp;
			n1.next.prev=temp.next=n1;
		}
		size++;
	}
	
	//traversal
	void traverse() {
		if(head==null) {
			System.out.println("There are no values");
			return;
		}
		Node3 t=head;
		System.out.print("head -> <-");
		do {
			System.out.print(t.data+"-> <-");
			t=t.next;
		}while(t!=head);
		System.out.println("tail -> <- haead");
	}
	
	//search by value
	void search(int v) {
		if(head==null) {
			System.out.println("There are no elements");
			return;
		}
		Node3 t=head;
		int i=0;
		do {
			if(t.data==v) {
				System.out.println("The value is present at"+i+"loc");
				return;
			}
			t=t.next;
			i++;
		}while(t!=head);
		System.out.println("The value not found");
	}
	
	//deletion
	void delete(int loc) {
		if(head==null) {
			System.out.println("There are no values");
			return;
		}
		
		//if only one node
		if(head==tail) {
			tail=head=null;
			size=0;
			return;
		}
		
		//delete at first
		if(loc==0) {
			head=head.next;
			head.prev=tail;
			tail.next=head;
			size--;
			return;
		}
		
		//delete at last
		if(loc==size-1) {
			tail=tail.prev;
			tail.next=head;
			head.prev=tail;
			size--;
			return;
		}
		
		//delete at specific loc
		Node3 t=head;
		
		for(int i=0;i<loc;i++) {
			t=t.next;
		}
		t.prev.next=t.next;
		t.next.prev=t.prev;
		size--;
	}
}

public class CircularDoublyLinkedList {
	public static void main(String[] args) {
		CDLL cd = new CDLL();
		cd.creation(20);
		cd.insert(0, 10);
		cd.insert(2, 40);
		cd.insert(2, 30);
		cd.traverse();
		cd.search(30);
//		cd.delete(0);
//		cd.delete(3);
		cd.delete(2);
		cd.traverse();
		
	}
}
