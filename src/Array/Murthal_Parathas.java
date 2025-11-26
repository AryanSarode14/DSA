package Array;

import java.util.*;

public class Murthal_Parathas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int p = sc.nextInt();
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		search(p, arr);
	}

	public static void search(int p, int[] arr) {
		int lo = 1;
		int hi = (int) (1e9);
		int ans = 0;
		while (lo <= hi) {
			int mid = (lo + hi) / 2;
			if (canpossible(arr, p, mid) == false) {
				lo = mid + 1;
			} else {
				ans = mid;
				hi = mid - 1;

			}
		}
		System.out.println(ans);

	}

	public static boolean canpossible(int[] arr, int p, int mid) {
		// TODO Auto-generated method stub
		int count = 0;

		for (int i = 0; i < arr.length; i++) {
			int time = 0;
			int j = 1;
			while (time + j * arr[i] <= mid) {
				count++;
				time += j * arr[i];
				j++;
			}
		}
		if (count >= p) {
			return true;
		} else {
			return false;
		}
	}
}
