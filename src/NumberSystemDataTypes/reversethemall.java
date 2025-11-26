package NumberSystemDataTypes;

import java.util.*;

public class reversethemall {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		long n = sc.nextLong();
		System.out.println(replace(n));

	}

	public static long replace(long n) {
		long mult = 1;
		long sum = 0;
		if (n == 0) {
			return 5;
		}

		while (n != 0) {
			 long rem = n % 10;
			if (rem == 0) {
				rem = 5;
			}
			sum = sum + rem * mult;
			mult = mult * 10;
			n = n / 10;
		}
		return sum;
	}

}
