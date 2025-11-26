package Array;

import java.util.*;

public class Painters_partition_problem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int k = sc.nextInt();
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		Boards_Count(k, arr);
	}

	public static void Boards_Count(int k, int[] arr) {
		int lo = 0;
		int hi = (int) (1e9);
		int ans = 0;
		while (lo <= hi) {
			int mid = (lo + hi) / 2;

			if (canpaint(arr, k, mid) == false) {
				lo = mid + 1;
			} else {
				ans = mid;
				hi = mid - 1;
			}
		}
		System.out.println(ans);
	}

	public static boolean canpaint(int[] arr, int k, int mid) {
		int time = 0;
		int painters = 1;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > mid) { 	
				return false;
			}
			if (time + arr[i] <= mid) {
				time += arr[i];
			} else {
				painters++;
				time = arr[i];
			}
		}

		if (painters > k) {
			return false;
		} else {
			return true;
		}
	}

}
