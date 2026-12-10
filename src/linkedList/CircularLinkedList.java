package linkedList;

class Node1{
	int data;
	Node1 next;
}

class CSLL{
	Node1 head;
	Node1 tail;
	int size;
	
	//creation
	void create(int v) {
		Node1 n=new Node1();
		n.data=v;
		n.next=n;
		head=tail=n;
		size=1;
	}
	
	//Insertion
	void insert(int loc,int v) {
		if(head==null) {
			create(v);
			return;
		}
		Node1 n1=new Node1();
		n1.data=v;
		
		//insertion at first
		if(loc==0) {
			n1.next=head;
			head=n1;
			tail.next=head;
		}
		
		//insertion at last
		else if(loc>=size) {
			n1.next=head;
			tail=tail.next=n1;
		}
		
		//insertion at middle
		else {
			Node1 temp=head;
			for(int i=0;i<loc-1;i++) {
				temp=temp.next;
			}
			n1.next=temp.next;
			temp.next=n1;
		}
		size++;
	}
	
	//traversal
	void traversal() {
		if(head==null) {
			System.out.println("There are no values");
			return;
		}
		Node1 t=head;
		System.out.print("head -> ");
//		do {
//			System.out.print(t.data+"->");
//			t=t.next;
//		}while(t!=head);
//		System.out.print("tail -> head");
		
		for(int i=0;i<size;i++) {
			System.out.print(t.data+"->");
			t=t.next;
		}
		System.out.print("tail -> head");
	}
	
	//searchByValue
	void search(int v) {
		if(head==null) {
			System.out.println("There are no elements");
			return;
		}
		Node1 t=head;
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
}
public class CircularLinkedList {
	public static void main(String[] args) {
		CSLL cll=new CSLL();
		cll.create(20);
		cll.insert(0, 10);
		cll.insert(3, 40);
		cll.insert(2, 30);
		cll.search(10);
		cll.traversal();
	}
}
