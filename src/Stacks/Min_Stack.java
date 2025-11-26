package Stacks;

import java.util.Scanner;
import java.util.Stack;

public class Min_Stack {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = sc.nextInt();
		String[] arr = new String[n];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.next();
		}
		calc(arr);
	}

	public static void calc(String[] arr) {
		Stack<Integer> st = new Stack<>();
		Stack<Integer> min_st = new Stack<>();
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].equals("push")) {
				int x = sc.nextInt();
				st.push(x);

				if (min_st.isEmpty() || x < min_st.peek()) {
					min_st.push(x);
				}
			} else if (arr[i].equals("getMin")) {
				System.out.print(min_st.peek() + " ");
			} else if (arr[i].equals("pop")) {
				int p = st.pop();

				if (!min_st.isEmpty() && p == min_st.peek()) {
					min_st.pop();
				}
			} else if (arr[i].equals("top")) {
				System.out.print(st.peek() + " ");
			}
		}
	}

}
