package Recursion;

import java.util.*;

public class last_occurunce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int item = sc.nextInt();
		System.out.println(Index(arr, item, arr.length -1));
	}

	private static int Index(int[] arr, int item, int idx) {
		// TODO Auto-generated method stub
		if(idx==0) {
			return -1;
		}
		if(arr[idx]==item) {
			return idx;
		}
		return Index(arr,item,idx-1);
	}

}
