package tree;

import java.util.LinkedList;
import java.util.Queue;

class Node{
	int data;
	Node left,right;
	Node(int data){
		this.data=data;
	}
}

class BT{
	public void preOrder(Node root) {
		if(root==null) {
			return;
		}
		
		System.out.print(root.data+" ");
		preOrder(root.left);
		preOrder(root.right);
	}
	
	public void inOrder(Node root) {
		if(root==null) {
			return;
		}
		
		inOrder(root.left);
		System.out.print(root.data+" ");
		inOrder(root.right);
	}
	
	public void postOrder(Node root) {
		if(root==null) {
			return;
		}
		
		postOrder(root.left);
		postOrder(root.right);
		System.out.print(root.data+" ");
	}
	
	public void levelOrder(Node root) {
		if(root == null) {
			return;
		}
		
		Queue<Node> q=new LinkedList<Node>();
		q.add(root);
		while(!q.isEmpty()) {
			Node current=q.poll();
			System.out.print(current.data+" ");
			if(current.left != null) {
				q.add(current.left);
			}
			if(current.right != null) {
				q.add(current.right);
			}
		}
	}
	
	//Search
	boolean search(Node root, int data) {
		if(root == null) {
			return false;
		}
		if(root.data==data) {
			return true;
		}
		if(search(root.left,data)) {
			return true;
		}
		return search(root.right,data);
	}
}
public class BinaryTree {
	public static void main(String[] args) {
		Node r=new Node(1);
		r.left=new Node(2);
		r.right=new Node(3);
		r.left.left=new Node(4);
		r.left.right=new Node(5);
		r.right.left=new Node(6);
		r.right.right=new Node(7);
		
		BT b=new BT();
		System.out.println("PreOrder");
		b.preOrder(r);
		System.out.println("\n InOrder");
		b.inOrder(r);
		System.out.println("\n PostOrder");
		b.postOrder(r);
		System.out.println("\n LevelOrder");
		b.levelOrder(r);
		
		System.out.println();
		if(b.search(r, 4)){
			System.out.println("The value found");
		}else {
			System.out.println("Not found");
		}
		
	}

}
