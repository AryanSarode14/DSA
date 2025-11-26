package NumberSystemDataTypes;

import java.util.*;

public class lcm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		System.out.println(lcm(a, b));

	}

	public static int lcm(int a, int b) {
		int i = 2;
		int mult = 1;
		int sum = 0;
		while (a != 1 || b != 1) {
			if (a % i == 0 && b % i == 0) {
				a /= i;
				b /= i;
				mult *= i;
			} else if (a % i == 0 || b % i == 0) {
				if (a % i == 0) {
					a /= i;
					mult *= i;
				} else if (b % i == 0) {
					b /= i;
					mult *= i;
				}

			} else {
				i++;
			}
		}
		return mult;
	}

}
