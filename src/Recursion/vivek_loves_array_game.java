package Recursion;

import java.util.*;

public class vivek_loves_array_game {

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
			int ans = MaximumScore(arr, 0, n - 1);
			System.out.println(ans);
		}
	}

	private static int MaximumScore(int[] arr, int i, int j) {
		// TODO Auto-generated method stub
		if (i == j) {
			return 0;
		}
		int total_sum = 0;
		for (int k = i; k <=j; k++) {
			total_sum += arr[k];
		}

		int left_sum = 0;

		for (int k = i; k < j; k++) {
			left_sum += arr[k];

			int right_sum = total_sum - left_sum;
			if (left_sum == right_sum) {
				int ans = 1 + Math.max(MaximumScore(arr, i, k), MaximumScore(arr, k + 1, j));
				return ans;
			}

		}
		return 0;
	}

}
