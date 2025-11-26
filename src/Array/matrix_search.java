package Array;

import java.util.*;

public class matrix_search {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		int[][] arr = new int[n][m];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				arr[i][j] = sc.nextInt();
			}
		}
		int a = sc.nextInt();
		if(search(arr, a)==true) {
			System.out.println("1");
		}
		else {
			System.out.println("0");
		}
	}

	public static boolean search(int[][] arr, int a) {
		// TODO Auto-generated method stub
		int row = 0;
		int col = arr[0].length-1;
		while (row < arr.length && col >= 0) {
			if (arr[row][col] == a) {
				return true;
			} else if (arr[row][col] < a) {
				row++;
			} else {
				col--;
			}
		}
		return false;
	}

}
