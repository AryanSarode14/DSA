package Array;

import java.util.Scanner;

public class Max_Value {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int a = Max(arr);
		System.out.println(a);
	}

	public static int Max(int[] arr) {
		int sum = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			sum = Math.max(sum, arr[i]);
		}
		return sum;
	}

}
