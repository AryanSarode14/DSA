package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Arrays_Target_sum_triplet {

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
		tripletsum(arr, t);

	}

	public static void tripletsum(int[] arr, int t) {
		for (int a = 0; a < arr.length; a++) {
			int i = a + 1;
			int j = arr.length - 1;
			while (i < j) {
				int sum = arr[a] + arr[i] + arr[j];
				if (sum == t) {
					System.out.println(arr[a] + ", " + arr[i] + " and " + arr[j]);
					i++;
					j--;
				} else if (sum > t) {
					j--;
			
				}
				else {
					i++;
				}
			}
		}

	}

}
