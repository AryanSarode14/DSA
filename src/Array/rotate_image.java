package Array;

import java.util.*;

public class rotate_image {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[][] arr = new int[n][n];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		rotate(arr, n);
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}

	public static void rotate(int[][] arr, int n) {
		// TODO Auto-generated method stub
		transpose(arr);

		for (int a = 0; a < arr.length; a++) {
			int i = 0;
			int j = n - 1;
			while (i < j) {
				int temp = arr[i][a];
				arr[i][a] = arr[j][a];
				arr[j][a] = temp;
				i++;
				j--;
			}
		}

	}

	public static void transpose(int[][] arr) {
		// TODO Auto-generated method stub
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr[0].length; j++) {
				int temp = arr[i][j];
				arr[i][j] = arr[j][i];
				arr[j][i] = temp;
			}
		}
	}

}
