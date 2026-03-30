package 查找;

public class SeqSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = { 1, 9, 11, -1, 34, 89 }; // 没有顺序的数组
		int index = seqSearch(arr, 11);
		if (index == -1) {
			System.out.println("没有找到");
		} else {
			System.out.println("11的下标为" + index);
		}
	}

	// 此处实现的顺序查找是找到一个满足条件的值，就返回
	// 若要返回全部，则遍历全部，然后放入一个集合中
	public static int seqSearch(int[] arr, int value) {
		// 顺序查找时逐一比对，发现有相同值，就返回下标
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == value) {
				return i;
			}
		}
		return -1;
	}
}
