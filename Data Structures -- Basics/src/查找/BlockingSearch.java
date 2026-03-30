package 查找;

import java.util.Scanner;

public class BlockingSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] index = { 31, 62, 88 };
		int[] array = { 14, 31, 8, 22, 18, 43, 62, 49, 35, 52, 88, 78, 71, 83, 100 };
		Scanner scan = new Scanner(System.in);
		System.out.println("请输入要查找的数：");
		int a = scan.nextInt();
		System.out.printf("该数的索引为" + blockSearch(index, array, a, 6));
	}

	/**
	 * 分块查找
	 * 
	 * @param index 每个元素代表的是每块的最大值
	 * @param array 代表的是要查找的数组
	 * @param key   代表要查找的元素
	 * @param m     代表每个块的大小
	 * @return
	 */
	public static int blockSearch(int[] index, int[] array, int key, int m) {
		int i = search(index, key);
		if (i < 0)
			return -1;
		for (int j = m * i, length = j + m; j < length; j++) {
			if (array[j] == key)
				return j;
		}
		return -1;
	}

	public static int search(int[] index, int key) {
		int start = 0;
		int end = index.length - 1;
		if (key > index[end])
			return -1;
		while (start <= end) {
			int mid = start + ((end - start) >> 1);
			if (index[mid] >= key) {
				end = mid - 1;
			} else {
				start = mid + 1;
			}
		}
		return start;
	}

}
