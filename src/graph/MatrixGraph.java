package graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

//Node creation
class Graph_node{
	int index;
	char data;
	boolean visited;
	Graph_node(int index, char data) {
		this.index=index;
		this.data=data;
	}
}

//Building the relation b/w the nodes
class Graph{
	List<Graph_node> list;// = new ArrayList<Graph_node>();
	int[][] a;
	
	//initialization
	Graph(List<Graph_node> list) {
		this.list=list;
		a=new int[list.size()][list.size()];
	}
	
	//creating a path b/w the nodes
	void addPath(int row,int col) {
		a[row][col]=a[col][row]=1;
	}
	
	//traversal
	void display() {
		System.out.println("A B C D E");
		System.out.println("----------");
		for(int row=0; row<a.length;row++) {
			for(int col=0; col<a[row].length;col++) {
				System.out.print(a[row][col]+" ");
			}
			System.out.println();
		}
	}
	
	//get neighbours
	List<Graph_node> getneighbours(Graph_node node){
		//listing the neighours
		List<Graph_node> neighbours=new ArrayList<Graph_node>();
		//constant row
		int row=node.index;
		//fetching for the neighbours
		for(int col=0;col<a[row].length;col++) {
			if(a[row][col]==1) {
				neighbours.add(list.get(col));
			}
		}
		return neighbours;
	}
	
	//BFS
	void bfs(Graph_node node) {
		// to make all the nodes uninitialised, where we can reuse the bfs
		for(Graph_node x:list) {
			x.visited=false;
		}
		Queue<Graph_node> q=new LinkedList<Graph_node>();
		node.visited=true;
		q.add(node);
		while(!q.isEmpty()) {
			Graph_node current = q.poll();
			System.out.print(current.data+" ");
			List<Graph_node> neighbours = getneighbours(current);
			for(Graph_node nodes:neighbours) {
				if(!nodes.visited) {
					nodes.visited=true;
					q.add(nodes);
				}
			}
		}
	}
	
	//DFS
	void dfs(Graph_node node) {
			// to make all the nodes uninitialised, where we can reuse the dfs
			for(Graph_node x:list) {
				x.visited=false;
			}
			Stack<Graph_node> s=new Stack<Graph_node>();
			node.visited=true;
			s.push(node);
			while(!s.isEmpty()) {
				Graph_node current = s.pop();
				System.out.print(current.data+" ");
				List<Graph_node> neighbours = getneighbours(current);
				for(Graph_node nodes:neighbours) {
					if(!nodes.visited) {
						nodes.visited=true;
						s.push(nodes);
					}
				}
			}
		}
}
public class MatrixGraph {
	public static void main(String[] args) {
		//node creation
		Graph_node A=new Graph_node(0,'A');
		Graph_node B=new Graph_node(1,'B');
		Graph_node C=new Graph_node(2,'C');
		Graph_node D=new Graph_node(3,'D');
		Graph_node E=new Graph_node(4,'E');
		
		//List of nodes
		List<Graph_node> list=Arrays.asList(A,B,C,D,E);
		
		//path creation
		Graph g=new Graph(list);
		g.addPath(0, 1);
		g.addPath(0, 2);
		g.addPath(0, 3);
		g.addPath(1, 4);
		g.addPath(2, 3);
		g.addPath(3, 4);
		
		g.display();
		
		//fetching the neighbours
		System.out.print("\nNeighbours of '"+list.get(0).data+"' is =>");
		
		List<Graph_node> ne=g.getneighbours(list.get(0));
		for(Graph_node x:ne) {
			System.out.print(x.data+" ");
		}
		
		System.out.println("\n=====BFS=====");
		g.bfs(list.get(0));
		System.out.println("\n=====BFS=====");
		g.bfs(list.get(4));
		
		System.out.println("\n=====DFS=====");
		g.dfs(list.get(0));
		System.out.println("\n=====DFS=====");
		g.dfs(list.get(4));
	}
}
