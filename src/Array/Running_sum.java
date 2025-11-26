package Array;

import java.util.Scanner;

public class Running_sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		runningsum(arr);
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
	}
	public static void runningsum(int[] arr) {
		int[] a=new int[arr.length];
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j <= i; j++) {
				a[i]+=arr[j];
			}
		}
		for (int i = 0; i < a.length; i++) {
			arr[i]=a[i];
		}
	}

}
