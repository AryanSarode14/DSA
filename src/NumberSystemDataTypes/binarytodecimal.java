package NumberSystemDataTypes;

import java.util.Scanner;

public class binarytodecimal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rem;
		int sum = 0;
		int  i= 0;
		while (n > 0) {
			rem = n % 10;
			sum += rem * Math.pow(2, i);
			n = n / 10;
			i++;
		}
		System.out.println(sum);
	}

}
