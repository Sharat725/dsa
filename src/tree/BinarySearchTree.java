package tree;

import java.util.LinkedList;
import java.util.Queue;

class Node1{
	int data;
	Node1 left, right;
	public Node1(int data) {
		this.data=data;
	}
}

class BST{
	Node1 root;
	void insert(int v) {
		root = insertion(root,v);
	}
	
	Node1 insertion(Node1 rt, int d) {
		if(rt==null) {
			return new Node1(d);
		}
		if(d<rt.data) {
			rt.left=insertion(rt.left, d);
		}
		else if (d>rt.data) {
			rt.right=insertion(rt.right, d);
		}
		return rt;
	}
	
	public void preOrder(Node1 root) {
		if(root==null) {
			return;
		}
		
		System.out.print(root.data+" ");
		preOrder(root.left);
		preOrder(root.right);
	}
	
	public void inOrder(Node1 root) {
		if(root==null) {
			return;
		}
		
		inOrder(root.left);
		System.out.print(root.data+" ");
		inOrder(root.right);
	}
	
	public void postOrder(Node1 root) {
		if(root==null) {
			return;
		}
		
		postOrder(root.left);
		postOrder(root.right);
		System.out.print(root.data+" ");
	}
	
	public void levelOrder(Node1 rt) {
		if(rt == null) {
			return;
		}
		
		Queue<Node1> q=new LinkedList<Node1>();
		q.add(rt);
		while(!q.isEmpty()) {
			Node1 current=q.poll();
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
	boolean search(Node1 rt, int data) {
		if(rt == null) {
			return false;
		}
		if(rt.data==data) {
			return true;
		}
		if(data < rt.data) {
			return search(rt.left,data);
		}
		return search(rt.right,data);
	}
}
public class BinarySearchTree {
	public static void main(String[] args) {
		BST bst = new BST();
		bst.insert(10);
		bst.insert(5);
		bst.insert(20);
		bst.insert(14);
		bst.insert(8);
		bst.insert(21);
		bst.insert(4);
		
		System.out.println("PreOrder");
		bst.preOrder(bst.root);
		System.out.println("\n InOrder");
		bst.inOrder(bst.root);
		System.out.println("\n PostOrder");
		bst.postOrder(bst.root);
		System.out.println("\n LevelOrder");
		bst.levelOrder(bst.root);
		
		System.out.println();
		if(bst.search(bst.root, 14)){
			System.out.println("The value found");
		}else {
			System.out.println("Not found");
		}
	}

}
