package 图;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * 
 * @author 21626
 *要求：输入结点及结点数，各个边的连接情况，输出邻接矩阵
 */
public class DFS_ {

	    //结点
	    private ArrayList<String> nodeList;
	    //邻接矩阵
	    private int[][] arr;
	    //boolean数组，记录某个结点是否被访问
	    private boolean[] isVisited;

	    
	    /**
	     * 构造器初始化参数
	     * @param n 结点个数
	     */
	    public Graph(int n){
	        nodeList = new ArrayList<String>(n);
	        arr = new int[n][n];
	        isVisited = new boolean[n];
	    }

	    /**
	     * 插入结点
	     * @param nodeValue
	     */
	    public void insertNode(String nodeValue){
	        nodeList.add(nodeValue);
	    }

	    /**
	     * 无向图添加边，连接则为1，否则则为0
	     * @param v1 结点1
	     * @param v2 结点2
	     * @param weight 权值
	     */
	    public void insertArr(int v1, int v2, int weight){
	        arr[v1][v2] = weight;
	        arr[v2][v1] = weight;
	    }

	    /**
	     * 显示图
	     */
	    public void showGraph(){
	        for (int[] link : arr){
	            System.out.println(Arrays.toString(link));
	        }
	    }

	    /**
	     * 获取第一个邻接结点的下标
	     * @param v 初始结点的下标
	     * @return 如果存在就返回对应的下标，否则返回-1
	     */
	    public int getFirstNeighbor(int v){
	        for (int i = 0; i < nodeList.size(); i++) {
	            if (arr[v][i] > 0){
	                return i;
	            }
	        }
	        return -1;
	    }

	    /**
	     * 根据上一个邻接结点来获取下一个邻接结点（即w存在，但是w已经被访问的情况）
	     * @param v1 初始结点1下标
	     * @param v2 初始结点2下标
	     * @return 如果存在就返回对应的下标，否则返回-1
	     */
	    public int getNextNeighbor(int v1, int v2){
	        //即在第一个初始结点的邻接矩阵中，寻找下一个未访问的邻接结点
	        //为什么是i是从v2+1起，因为下一个邻接结点在w即v2（存在的第一结点，但是已被遍历）的后面-->按照结点顺序原则选择结点
	        for (int i = v2 + 1; i < nodeList.size(); i++) {
	            if (arr[v1][i] > 0){
	                return i;
	            }
	        }
	        return -1;
	    }

	    /**
	     * 深度优先遍历算法（只是在邻接矩阵的一行中体现）
	     * @param isVisited 结点访问数组
	     * @param v 初始结点的下标
	     */
	    public void dfs(boolean[] isVisited, int v){
	        //输出第一个初始结点的值
	        System.out.print(nodeList.get(v));
	        //将初始结点v设置为已访问
	        isVisited[v] = true;
	        //查找初始结点v的第一个邻接结点w
	        int w = getFirstNeighbor(v);
	        //说明w存在
	        while (w != -1){
	            //若w没有被访问过,一直向下递归
	            if (!isVisited[w]){
	                dfs(isVisited,w);
	            }
	            //若w被访问过，则退回v继续寻找下一个邻接结点重置w的值
	            w = getNextNeighbor(v, w);
	        }

	    }

	    /**
	     * 遍历所有结点
	     */
	    public void dfs(){
	        for (int i = 0; i < nodeList.size(); i++) {
	            //如果没有被访问过，则进行遍历
	            if (!isVisited[i]){
	                dfs(isVisited,i);
	            }
	        }
	    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
        Graph graph = new Graph(n);
        String[] nodeList = {"A","B","C","D","E"};
        for (String nodeValue : nodeList){
            graph.insertVertex(nodeValue);
        }
        //A-B A-C A-D B-D C-D C-E D-E
        graph.insertArr(0,1,1);
        graph.insertArr(0,2,1);
        graph.insertArr(0,3,1);
        graph.insertArr(1,3,1);
        graph.insertArr(2,3,1);
        graph.insertArr(2,4,1);
        graph.insertArr(3,4,1);

        graph.showGraph();
        graph.dfs();
	}

}


