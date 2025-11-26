package Array;

import java.util.*;

public class LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int search = sc.nextInt();
		int result =search(arr, search);
		System.out.println(result);
	}

	public static int search(int[] arr, int s) {
		for (int i = 0; i < arr.length; i++) {
			if (s == arr[i]) {
				return i;
			}
		}
		return -1;
	}

}
