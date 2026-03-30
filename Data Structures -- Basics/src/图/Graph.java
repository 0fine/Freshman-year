package 图;

import java.util.ArrayList;
import java.util.Arrays;

public class Graph {
 
	private ArrayList<String> vertexList;  //存储结点（顶点）集合
	private int[][] edges; //存储图对应的邻接矩阵
	private int numOfEdges;  //表示边的数目
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//测试图
		int n = 5;  //结点的个数
		String Vertexes[] = {"A","B","C","D","E"};
		
		//创建图对象
		Graph graph = new Graph(n);
		//循环的添加顶点
		for(String vertex:Vertexes) {
			graph.insertVertex(vertex);
		}
		
		//添加边
		//A-B A-C B-C B-D B-E
		graph.inserEdge(0,1,1);  //A-B
		graph.inserEdge(0,2,1);
		graph.inserEdge(1,2,1);
		graph.inserEdge(1,3,1);
		graph.inserEdge(1,4,1);
		
		//显示一把邻接矩阵
		graph.showGraph();
	}

	/**
	 * 构造器：初始化参数
	 * @param n 结点个数
	 */
	public Graph(int n) {
		//初始化矩阵和vertexList
		edges = new int[n][n];
		vertexList = new ArrayList<String>(n);
		numOfEdges = 0;
	}
	
	
	//图中常用方法
	//返回结点的个数
	public int getNumOfVertex() {
		return vertexList.size();
	}
	
	//显示图对应的矩阵
	public void showGraph() {
		for(int[] link:edges) {
			System.out.println(Arrays.toString(link));
		}
	}
	
	//得到边的数目
	public int getNumOfEdges() {
		return numOfEdges;
	}
	
	//返回结点i（下标）对应的数据
	public String getValueByIndex(int i) {
		return vertexList.get(i);
	}
	
	/**
	 * 无向图添加边，连接则为1，否则为0
	 * @param v1 结点1
	 * @param v2 结点2
	 * @return
	 */
	//返回v1和v2的权值
	public int getWeight(int v1,int v2) {
		return edges[v1][v2];
	}
	
	
	
	
	
	
	
	//插入结点
	public void insertVertex(String vertex) {
		vertexList.add(vertex);
	}
	
	
	//添加边
	/**
	 * 
	 * @param v1 表示点的下标，即是第几个顶点
	 * @param v2
	 * @param weight 表示权的值
	 */
	public void inserEdge(int v1,int v2,int weight) {
		edges[v1][v2] = weight;
		edges[v2][v1] = weight;
		numOfEdges++;
	}
	
}
