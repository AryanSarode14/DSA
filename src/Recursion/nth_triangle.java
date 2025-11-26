package Recursion;

import java.util.*;

public class nth_triangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		calculate(n, 0);

	}

	public static void calculate(int n, int curr) {
		if (n == 0) {
			System.out.println(curr);
			return;
		}
		calculate(n - 1, curr + n);
	}

}
