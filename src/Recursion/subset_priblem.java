package Recursion;

import java.util.*;

public class subset_priblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		int target = sc.nextInt();
		subset(arr, target, "", 0);
		System.out.println();
		System.out.println(count(arr, target, "", 0));

	}

	public static void subset(int[] arr,int target, String ans,int idx) {
		if(idx==arr.length) {
			if(target==0) {
				System.out.print(ans+" ");
			}
			return;
		}
			subset(arr, target-arr[idx], ans+arr[idx]+" ",idx+1);
			subset(arr, target, ans, idx+1);
		
	}
	public static int count(int[] arr,int target, String ans,int idx) {
		if(idx==arr.length) {
			if(target==0) {
				return 1;
			}
			return 0;
		}
			int a=count(arr, target-arr[idx], ans+arr[idx],idx+1);
			int b=count(arr, target, ans, idx+1);
			return a+b;
		
	}
}
