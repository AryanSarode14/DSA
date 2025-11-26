package Recursion;

import java.util.*;

import NumberSystemDataTypes.prime;

public class fibonaci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(print_fibo(n));
		
	}
	public static int print_fibo(int n) {
		
		if(n==1 || n==0) {
			return n;
		}
		
		int n1=print_fibo(n-1);
		int n2=print_fibo(n-2);
		return n1 + n2;
	}

}
