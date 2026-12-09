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
		if(head==null) {
		Node n=new Node();
		n.data=v;
//		n.next=null;
		head=tail=n;
		size=1;
		}
		else {
		System.out.println("Already created go for insertion");
		}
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
//			n1.next=null;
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
	
	//search by value
	void search(int v) {
		if(head==null) {
			System.out.println("There are no elements");
			return;
		}
		Node t=head;
		int i=0;
		while(t!=null) {
			if(t.data==v) {
				System.out.println("The value is present in "+i+" loc");
				return;
			}
			t=t.next;
			i++;
		}
		System.out.println("The value not found");
	}
	
	//Deletion
	void delete(int loc) {
		if(head==null) {
			System.out.println("There are no elements");
			return;
		}
		
		//only one node
		if(head==tail) {
			head=tail=null;
			size=0;
			return;
		}
		
		//delete at first
		if(loc==0) {
			head=head.next;
			size--;
			return;
		}
		
		//delete at last
		if(loc==size-1) {
			Node temp=head;
			while(temp.next!=tail) {
				temp=temp.next;
			}
			temp.next=null;
			tail=temp;
			size--;
			return;
		}
		
		//delete at middle
		Node t=head;
		for(int i=0;i<loc-1;i++) {
			t=t.next;
		}
		t.next=t.next.next;
		size--;
	}
	
	//find the middle element
	void middle() {
		Node slow=head,fast=head;  //fast=head(2nd even middle element)  fast=head.next(1st even middle element)
		while(fast!=null && fast.next != null) {
			slow=slow.next;
			fast=fast.next.next; 
		}
		System.out.println("The middle value is "+slow.data);
	}
	
	// reverse the linked list
	void reverse() {
		Node prev=null,next=null,cur=head;
		tail=head;
		while(cur!=null) {
			next=cur.next;
			cur.next=prev;
			prev=cur;
			cur=next;
		}
		head=prev;
		traversal();
	}
	//Traversal
	void traversal() {
		if(head==null) {
			System.out.println("There are no elements");
			return;
		}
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
//		s1.create(70);
		s1.insert(3, 40);
		s1.insert(2, 30);
//		s1.delete(0);
//		s1.delete(3);
//		s1.delete(2);
//		s1.traversal();
//		System.out.println();
//		s1.search(40);
		s1.middle();
		s1.reverse();
		
	}
}
