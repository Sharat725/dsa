package linkedList;

class Node{
	int data;
	Node next;
}

class SLL {
	Node head;
	Node tail;
	int size;
	
	//Creation
	void create(int v) {
		Node n=new Node();
		n.data=v;
		n.next=null;
		head=tail=n;
		size=1;
	}
	
	//Insertion
	void insert(int loc,int v) {
		if(head==null) {
			create(v);
			return;
		}
		
		Node n1=new Node();
		n1.data=v;
		
		//Insertion at first
		if(loc==0) {
			n1.next=head;
			head=n1;
		}
		
		//insertion at last
		else if(loc>=size) {
			n1.next=null;
			tail=tail.next=n1;
		}
		
		//insertion at middle
		else {
			Node temp=head;
			for(int i=0;i<loc-1;i++) {
				temp=temp.next; //traverse
			}
			n1.next=temp.next;
			temp.next=n1;
		}
		size++;
	}
	
	//Traversal
	void traversal() {
		Node t=head;
		System.out.print("head ->");
		while(t != null) {
			System.out.print(t.data+"->");
			t=t.next;
		}
		System.out.print("tail");
	}
	

}

public class SingleLinkedList{
	public static void main(String[] args) {
		SLL s1=new SLL();
		s1.create(20);
		s1.insert(0, 10);
		s1.insert(3, 40);
		s1.insert(2, 30);
		s1.traversal();
	}
}
