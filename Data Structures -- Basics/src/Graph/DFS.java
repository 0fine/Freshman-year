package Graph;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * @author 21626
 *要求：输入结点及结点数，各个边的连接情况，输出邻接矩阵
 */
public class DFS {
	private static class Node { 
        
        public int value; //节点值           
        public Node left;  //左节点            
        public Node right; //右节点
 
        public Node(int value, Node left, Node right) { 
            this.value = value; 
            this.left = left; 
            this.right = right; 
        } 
    } 
 
    public static void dfs(Node treeNode) { 
        if (treeNode == null) { 
            return; 
        } 
        // 遍历节点 
        process(treeNode);
        // 遍历左节点 
        dfs(treeNode.left); 
        // 遍历右节点 
        dfs(treeNode.right); 
    }

}
