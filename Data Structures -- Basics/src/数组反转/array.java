package 数组反转;

import java.util.Arrays;

public class array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = new int[]{1,2,3,4,5};  //创建一个一维数组
		System.out.println(Arrays.toString(a));  //输出数组a
		
		int[] aa = new int[a.length];   //创建一个新数组，该数组的长度为a.length
		for(int i = 0;i<a.length;i++) {   //遍历数组a,将其反转输出到数组aa中
			aa[i] = a[a.length -1 -i];
		}
		
		System.out.println(Arrays.toString(aa));  //输出数组aa
	} 

}
