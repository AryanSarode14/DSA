package Array;

import java.util.*;

public class Pair_Of_Roses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while (t > 0) {
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		Arrays.sort(arr);
		int m = sc.nextInt();
		calcroses(arr, m);
		t--;
		}
	}

	public static void calcroses(int[] arr, int m) {
		int i = 0;
		int j = arr.length - 1;
		int r1 = 0, r2 = 0;
		while (i < j) {
			int sum = arr[i] + arr[j];
			if (sum == m) {
				r1 = arr[i];
				r2 = arr[j];
				i++;
				j--;
			} else if (sum < m) {
				i++;
			} else {
				j--; 
			}
		}
		System.out.println("Deepak should buy roses whose prices are "+r1+" and "+r2+".");
		System.out.println();
	}
}
