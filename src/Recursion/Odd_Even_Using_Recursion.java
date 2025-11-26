package Recursion;

import java.util.*;

public class Odd_Even_Using_Recursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		Dec(n);
	}

	private static void Dec(int n) {
		// TODO Auto-generated method stub
		if (n == 0) {
			return;
		}
		if (n % 2 != 0) {
			System.out.println(n);
			
		}
		Dec(n - 1);
		if(n%2==0) {
			System.out.println(n);
		}
	}
}
