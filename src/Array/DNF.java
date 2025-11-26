 package Array;

import java.util.*;

public class DNF {
	public static void main(String args[]) {
		Scanner scn = new Scanner(System.in);
		int n = scn.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < n; i++)
			arr[i] = scn.nextInt();
		sortColors(arr);
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

	public static void sortColors(int[] arr) {
		// Write your code here
		int left=0;
		int right=arr.length-1;
		int i=0;
		while (i<=right) {
			if (arr[i] == 0) {
				 int temp=arr[i];
				 arr[i]=arr[left];
				 arr[left]=temp;
				 left++;
				 i++;
			} else if (arr[i] == 1) {
				i++;
			} else {
				 int temp=arr[i];
				 arr[i]=arr[right];
				 arr[right]=temp;
				right--;
			}
		}

	}
}