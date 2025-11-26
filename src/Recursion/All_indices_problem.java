package Recursion;

import java.util.*;

public class All_indices_problem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int item = sc.nextInt();
		indices(arr, item, 0, "");
	}

	private static void indices(int[] arr, int item, int index, String ans) {
		// TODO Auto-generated method stub
		if (index == arr.length) {
			System.out.print(ans);
			return;
		}

		if (arr[index] == item) {
			indices(arr, item, index + 1, ans + index + " ");
		} else {
			indices(arr, item, index + 1, ans);
		}
	}

}
