package Graph;

import java.util.LinkedList;

import org.w3c.dom.Node;

public class BFS {

	/** 
	 * 使用队列实现 bfs 
	 * @param root 
	 */ 
	private static void bfs(Node root) { 
	    if (root == null) { 
	        return; 
	    } 
	    Queue<Node> stack = new LinkedList<>(); 
	    stack.add(root); 
	 
	    while (!stack.isEmpty()) { 
	        Node node = stack.poll(); 
	        System.out.println("value = " + node.value); 
	        Node left = node.left; 
	        if (left != null) { 
	            stack.add(left); 
	        } 
	        Node right = node.right; 
	        if (right != null) { 
	            stack.add(right); 
	        } 
	    } 
	} 




}
