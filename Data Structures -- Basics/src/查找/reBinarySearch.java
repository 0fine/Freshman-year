package 查找;

import java.util.ArrayList;
import java.util.List;

public class reBinarySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[] = {1,8,10,89,1000,1000,1234};
		List resIndexList=rebinarySearch(arr,0,arr.length-1,100);
		System.out.println("resIndexList=" + resIndexList);
	}

	public static ArrayList rebinarySearch(int[] arr, int left, int right, int findVal) {

		// 当left > right时，说明递归整个数组，但未找到
		if (left > right) {
			return new ArrayList(); // 返回一个空集合，代码结束
		}

		int mid = (left + right) / 2;
		int midVal = arr[mid];

		if (findVal > midVal) { // 向右递归
			return rebinarySearch(arr, mid + 1, right, findVal);
		} else if (findVal < midVal) { // 向左递归
			return rebinarySearch(arr, mid - 1, 1, findVal);
		} else {

			ArrayList<Integer> resIndexlist = new ArrayList<Integer>();

			int temp = mid - 1; // mid向左边去的第一个
			while (true) {
				if (temp < 0 || arr[temp] != findVal) { // 退出
					break;
				}
				// 否则，将temp放入resIndexlist中
				resIndexlist.add(temp);
				temp -= 1; // temp左移
			}

			resIndexlist.add(mid); //

			temp = mid + 1; // mid向左边去的第一个
			while (true) {
				// temp >arr.length-1 表示已将右边元素扫描完毕
				if (temp > arr.length - 1 || arr[temp] != findVal) { // 退出
					break;
				}
				// 否则，将temp放入resIndexlist中
				resIndexlist.add(temp);
				temp += 1; // temp右移
			}

			return resIndexlist;
		}
	}

}

//在找到mid值时，不要马上返回
//向mid索引值的左边扫描，将所有满足1000的元素的下标，加入到ArrayList
//向mid索引值的右边扫描，将所有满足1000的元素的下标，加入到ArrayList
//将ArrayList返回
