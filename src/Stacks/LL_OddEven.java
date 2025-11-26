package Stacks;

import java.util.*;
import java.util.Stack;

public class LL_OddEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		Arrange(arr);
	}

	private static void Arrange(int[] arr) {
		// TODO Auto-generated method stub
		int[] ans = new int[arr.length];
		Stack<Integer> st = new Stack<>();
		int idx = 0;

		for (int i = 0; i < arr.length; i++) {
			if (st.peek() % 2 != 0) {
				ans[i] = arr[st.pop()];
			}
		}
		for (int i = 0; i < ans.length; i++) {
			System.out.print(ans[i] + " ");
		}
	}

}
