package Array;

import java.util.*;

public class Array_target_sum_pair {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		Arrays.sort(arr);
		int t = sc.nextInt();
		sumpair(arr, t);
	}

	public static void sumpair(int[] arr, int t) {
		// TODO Auto-generated method stub
		int i = 0;
		int j = arr.length - 1;
		int sum = 0;
		while (i < j) {
			sum = arr[i] + arr[j];
			if (sum == t) {
				System.out.println(arr[i] + " and " + arr[j]);
				i++;
				j--;
			} else if (sum < t) {
				i++;
			} else {
				j--;
			}
		}
	}

}
