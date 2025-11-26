package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Majority_Element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println(majority(arr));
	}

	public static int majority(int[] arr) {
		int ans=0;
		int var=0;
		for (int i = 0; i < arr.length; i++) {
			int count =0;
			for (int j = 0; j < arr.length; j++) {
				if(arr[i]==arr[j]) {
					count++;
				}
			}
			if(ans<=count) {
				ans=count;
				var=arr[i];
			}
		}
		return var;
	}
}
