package Array;

import java.util.Scanner;

public class Maximum_sum_path {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while (t-- > 0) {
			int n = sc.nextInt();
			int m = sc.nextInt();
			int[] arr1 = new int[n];
			for (int i = 0; i < arr1.length; i++) {
				arr1[i] = sc.nextInt();
			}
			int[] arr2 = new int[m];
			for (int i = 0; i < arr2.length; i++) {
				arr2[i] = sc.nextInt();
			}
			System.out.println(maximum_sum(arr1, arr2));
		}
	}

	public static int maximum_sum(int[] arr1, int[] arr2) {
		int i = 0;// arr1
		int j = 0;// arr2
		int s1 = 0;// arr1 start
		int s2 = 0;// arr2 start
		long ans = 0;
		while (i < arr1.length && j < arr2.length) {
			if (arr1[i] < arr2[j]) {
				i++;
			} else if (arr1[i] > arr2[j]) {
				j++;
			} else {
				long sum1 = 0;
				for (int k = s1; k <= i; k++) {
					sum1 += arr1[k];
				}

				long sum2 = 0;
				for (int k = s2; k <= j; k++) {
					sum2 += arr2[k];
				}
				ans += Math.max(sum1, sum2);
				i++;
				j++;
				s1 = i;
				s2 = j;

			}
		}
		long sum1 = 0;
		for (int k = s1; k < arr1.length; k++) {
			sum1 += arr1[k];
		}

		long sum2 = 0;
		for (int k = s2; k < arr2.length; k++) {
			sum2 += arr2[k];
		}
		ans += Math.max(sum1, sum2);
		return (int)(ans%1000_000_007);

	}

}
