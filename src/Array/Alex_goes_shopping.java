package Array;

import java.util.*;

public class Alex_goes_shopping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int q = sc.nextInt();
		for (int i = 0; i < q; i++) {
			int a = sc.nextInt();
			int k = sc.nextInt();
			shopping(arr, a, k);
		}
	}

	public static void shopping(int[] arr, int a, int k) {
		int count = 0;
		for (int i = 0; i < arr.length; i++) {

			if (a % arr[i] == 0) {
				count++;
			}
		}
		if (count >= k) {
			System.out.println("Yes");
		} else {
			System.out.println("No");
		}
	}
}
