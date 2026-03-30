package Sort;

import java.util.Arrays;

public class BubleSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 冒泡排序的时间复杂度O(n^2)，双层的嵌套循环
		int arr[] = { 3, 9, -1, 10, -2 };
		int temp = 0; // 临时变量x
		// 第一躺排序，就是将最大的数排在最后
		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = 0; j < arr.length - 1; j++) {
				// 如果前面的数比后面的数大，则交换
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;

				}

			}

			System.out.println("第" + (i + 1) + "躺排序后的数组：");
			System.out.println(Arrays.toString(arr));
		}

		/*
		 * 后面的代码均相同 //第二趟排序，将第二大的数排在倒数第二位 for(int j = 0;j<arr.length-1-1;j++) {
		 * //如果前面的数比后面的数大，则交换 if(arr[j]>arr[j+1]) { temp = arr[j]; arr[j]=arr[j+1];
		 * arr[j+1]=temp; } } System.out.println("第二堂排序后的数组：");
		 * System.out.println(Arrays.toString(arr));
		 * 
		 * 
		 * 
		 * //第三趟排序，将第三大的数排在倒数第三位 for(int j = 0;j<arr.length-1-2;j++) {
		 * //如果前面的数比后面的数大，则交换 if(arr[j]>arr[j+1]) { temp = arr[j]; arr[j]=arr[j+1];
		 * arr[j+1]=temp; } } System.out.println("第三堂排序后的数组：");
		 * System.out.println(Arrays.toString(arr));
		 * 
		 * 
		 * 
		 * //第四趟排序，将第四大的数排在倒数第四位 for(int j = 0;j<arr.length-1-3;j++) {
		 * //如果前面的数比后面的数大，则交换 if(arr[j]>arr[j+1]) { temp = arr[j]; arr[j]=arr[j+1];
		 * arr[j+1]=temp; } } System.out.println("第四堂排序后的数组：");
		 * System.out.println(Arrays.toString(arr));
		 */
	}

}
