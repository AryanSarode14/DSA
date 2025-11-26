package NumberSystemDataTypes;

import java.util.Scanner;

public class boston {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if (multiples(n) == sumofdidgits(n)) {
			System.out.println("1");
		} else {
			System.out.println("0");
		}

	}

	public static int multiples(int n) {
		int i = 2;
		int sum = 0;
//		if (n == 0 || n == 1) {
//			return n;
//		}
		while (n != 1) {
			if (n % i == 0) {
				n /= i;
				sum = sum + i;
				if (i == n) {
					i = 2;
				}
			} else {
				i++;
			}
		}
		return sum;
	}

	public static int sumofdidgits(int n) {
		int sum = 0;
		int rem;
		while (n > 0) {
			rem = n % 10;
			sum += rem;
			n = n / 10;
		}
		return sum;

	}
}