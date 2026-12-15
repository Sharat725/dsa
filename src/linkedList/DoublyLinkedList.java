package linkedList;

class Node2{
	int data;
	Node2 prev,next;
}

class DLL{
	Node2 head,tail;
	int size;
	
	//creation
	void creation(int v) {
		Node2 n=new Node2();
		n.data=v;
		n.prev=n.next=null;
		head=tail=n;
		size=1;
	}
	
	//insertion
	void insert(int loc,int v) {
		if(head==null) {
			creation(v);
			return;
		}
		Node2 n1=new Node2();
		n1.data=v;
		
		//insertion at first
		if(loc==0) {
			n1.next=head;
			n1.prev=null;
			head=head.prev=n1;
		}
		
		//insert at last
		else if(loc>=size) {
			n1.next=null;
			n1.prev=tail;
			tail=tail.next=n1;
		}
		
		//insert at middle
		else {
			Node2 temp=head;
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
		Node2 t=head;
		System.out.print("head -> <-");
		
		while(t!=null) {
			System.out.print(t.data+"-> <-");
			t=t.next;
		}
		System.out.println("tail");
	}
	
	//search by value
	void search(int v) {
		if(head==null) {
			System.out.println("There are no elements");
			return;
		}
		Node2 temp=head;
		int i=0;
		while(temp!=null) {
			if(temp.data==v) {
				System.out.println("The value present in "+i+" loc");
				return;
			}
			temp=temp.next;
			i++;
		}
		System.out.println("The value not found");
	}
	
	//reverse traversal
	void reverse() {
		if(tail==null) {
			System.out.println("There are no values");
			return;
		}
		Node2 t=tail;
		System.out.print("tail -> <-");
		while(t!=null) {
			System.out.print(t.data+"-> <-");
			t=t.prev;
		}
		System.out.println("head");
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
			head.prev=null;
			size--;
			return;
		}
		
		//delete at last
		if(loc==size-1) {
			tail=tail.prev;
			tail.next=null;
			size--;
			return;
		}
		
		//delete at specific loc
		Node2 t=head;
		
		for(int i=0;i<loc;i++) {
			t=t.next;
		}
		t.prev.next=t.next;
		t.next.prev=t.prev;
		size--;
	}
}
public class DoublyLinkedList {
	public static void main(String[] args) {
		DLL d1=new DLL();
		d1.creation(20);
		d1.insert(0, 10);
		d1.insert(2, 40);
		d1.insert(2, 30);
		d1.traverse();
		d1.search(40);
		d1.reverse();
//		d1.delete(0);
//		d1.delete(3);
		d1.delete(2);
		
		d1.traverse();
	}
}
