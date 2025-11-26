package Recursion;

import java.util.*;

public class tower_of_hanoi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		TOH(n, "A", "B", "C");

	}

	public static void TOH(int n, String src, String hlp, String dest) {
		if(n==0) {
			return;
		}
		TOH(n - 1, src, dest, hlp);
		System.out.println("Moving ring " + n + " from " + src + " to " + dest);
		TOH(n - 1, hlp, src, dest);
	}

}
