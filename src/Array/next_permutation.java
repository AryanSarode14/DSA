package Array;

import java.util.*;

public class next_permutation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while (t-- > 0) {
			int n = sc.nextInt();
			int[] arr = new int[n];
			for (int i = 0; i < arr.length; i++) {
				arr[i] = sc.nextInt();
			}
			next_permutation(arr);
			for (int i = 0; i < arr.length; i++) {
				System.out.print(arr[i] + " ");
			}
		}
	}

	public static void next_permutation(int[] arr) {
		// TODO Auto-generated method stub
		int index1 = -1;

		for (int i = arr.length - 2; i >= 0; i--) {

			if (arr[i] < arr[i + 1]) {
				index1 = i;
				break;
			}
		}

		if (index1 == -1) {
			reverse(arr, 0, arr.length - 1);
			return;
		}

		int index2 = -1;

		for (int i = arr.length - 1; i >= 0; i--) {
			if (arr[index1] < arr[i]) {
				index2 = i;
				break;
			}
		}
		// swapping

		int temp = arr[index1];
		arr[index1] = arr[index2];
		arr[index2] = temp;

	}

	public static void reverse(int[] arr, int i, int j) {
		// TODO Auto-generated method stub
		while (i <= j) {
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			i++;
			j--;
		}
	}

}
