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
}
public class DoublyLinkedList {
	public static void main(String[] args) {
		DLL d1=new DLL();
		d1.creation(20);
		d1.insert(0, 10);
		d1.insert(2, 40);
		d1.insert(2, 30);
		d1.traverse();
	}
}
