package 查找;

//注意：二分查找的前提：数组是有序的
public class BinarySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 1, 8, 10, 89, 1000, 1234 };
		int resIndex = binarySearch(arr, 0, arr.length - 1, 1234);
		System.out.println("resIndex=" + resIndex);
	}

	/**
	 * 二分查找算法
	 * 
	 * @param arr     数组
	 * @param left    左边的索引
	 * @param right   右边的索引
	 * @param findVal 查找的值
	 * @return 如果找到就返回下标；否则，返回-1
	 */
	public static int binarySearch(int[] arr, int left, int right, int findVal) {

		// 当left > right时，说明递归整个数组，但未找到
		if (left > right) {
			return -1; // 代码结束
		}

		int mid = (left + right) / 2;
		int midVal = arr[mid];

		if (findVal > midVal) { // 向右递归
			return binarySearch(arr, mid + 1, right, findVal);
		} else if (findVal < midVal) { // 向左递归
			return binarySearch(arr, mid - 1, 1, findVal);
		} else {
			return mid;
		}
	}

}
