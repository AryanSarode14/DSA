package Array;

import java.util.*;

public class Calculate_the_sum {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = sc.nextInt();
		long[] arr = new long[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int opn = sc.nextInt();
		calc(arr, opn);
	}

	public static void calc(long[] arr, int opn) {
		for (int i = 0; i < opn; i++) {
			int a = sc.nextInt();
			int n = arr.length;
			long temp[] = new long[n];

			for (int j = 0; j < arr.length; j++) {
				int cal = (j - a + n) % n;
				temp[j] = arr[cal] + arr[j];
			}
			arr = temp;
		}
		long ans = 0;
		for (int i = 0; i < arr.length; i++) {
			ans += arr[i];
		}
		ans = (long) (ans % ((Math.pow(10, 9)) + 7));
		System.out.println(ans);
	}
}
