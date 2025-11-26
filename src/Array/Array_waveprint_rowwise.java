package Array;

import java.util.*;

public class Array_waveprint_rowwise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int m = sc.nextInt();
		int n = sc.nextInt();
		int [][]arr=new int[m][n];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[0].length; j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		waveprint(arr);
	}
	public static void waveprint(int arr[][]) {
		 for (int row = 0; row < arr.length; row++) {
			if(row%2==0) {
				for (int col = 0; col < arr[0].length; col++) {
					System.out.print(arr[row][col]+", ");
				}
			}
			else {
				for (int col = arr[0].length-1; col >= 0; col--) {
					System.out.print(arr[row][col]+", ");
				}
			}
		}
		 System.out.println("END");
	}

}
