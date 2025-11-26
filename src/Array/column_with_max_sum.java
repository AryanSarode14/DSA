package Array;

import java.util.*;

public class column_with_max_sum {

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
		max_col_sum(arr);
	}

	public static void max_col_sum(int[][] arr) {
		// TODO Auto-generated method stub
		int ans = 0;
		int count = 0;
		for (int i = 0; i < arr[0].length; i++) {
			int sum = 0;
			for (int j = 0; j < arr.length; j++) {
				sum = sum + arr[j][i];
			}
			ans = Math.max(ans, sum);
			if (ans == sum) {
				count=i;
			}
		}
		System.out.println(++count + " " + ans);
	}

}
