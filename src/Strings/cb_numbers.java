package Strings;

import java.util.*;

public class cb_numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		String str = sc.next();
		substring(str);

	}

	public static void substring(String str) {
		int count = 0;
		boolean[] visited = new boolean[str.length()];
		for (int len = 1; len <= str.length(); len++) {
			for (int j = len; j <= str.length(); j++) {
				int i = j - len;
				String s = str.substring(i, j); // string number
				if (check_if_cb(Long.parseLong(s)) == true && Isvisited(visited, i, j - 1)) {
					count++;
					for (int k = i; k < j; k++) {
						visited[k] = true; // marked
					}
				}
			}
		}
		System.out.println(count);
	}

	private static boolean Isvisited(boolean[] visited, int i, int j) {
		// TODO Auto-generated method stub
		for (int k = i; k <= j; k++) {
			if (visited[k] == true)
				return false;
		}
		return true;
	}

	public static boolean check_if_cb(long n) {
		// TODO Auto-generated method stub
		if (n == 0 || n == 1) {
			return false;
		}

		int[] arr = { 2, 3, 5, 7, 11, 13, 17, 19, 23, 29 };
		for (int i = 0; i < arr.length; i++) {
			if (n == arr[i]) {
				return true;
			}
		}

		for (int i = 0; i < arr.length; i++) {
			if (n % arr[i] == 0) {
				return false;
			}
		}
		return true;
	}

}
