package graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Node creation
class Graph_node{
	int index;
	char data;
	Graph_node(int index, char data) {
		this.index=index;
		this.data=data;
	}
}

//Building the relation b/w the nodes
class Graph{
	List<Graph_node> list = new ArrayList<Graph_node>();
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
	}
}
