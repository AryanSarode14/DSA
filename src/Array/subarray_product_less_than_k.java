package Array;

import java.util.*;

public class subarray_product_less_than_k {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int k = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println(product_less_than_k(k, arr));

	}

	public static int product_less_than_k(int k, int[] arr) {
		int si = 0;
		int ei = 0;
		int p = 1;
		int ans = 0;
		while (ei < arr.length) {
			// growing
			p = p * arr[ei];
			// shrinking
			while (p >= k && si <= ei) {
				p = p / arr[si];
				si++;
			}
			// calculate
			ans = ans + (ei - si + 1);
			ei++;
		}
		return ans;
	}

}
