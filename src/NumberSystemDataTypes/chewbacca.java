package NumberSystemDataTypes;

import java.util.Scanner;

public class chewbacca {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		long n = sc.nextLong();
		System.out.println(chew(n));
	}

	public static long chew(long n) {
		long sum = 0;
		long mult = 1;
		while (n != 0) {
			long rem = n % 10;
			if (rem >= 5) {
				if (rem == 9 || (n / 10) == 0) {
					// print nothing
				} else {
					rem = 9 - rem;
				}
			}
			sum += rem * mult;
			mult = mult * 10;
			n = n / 10;

		}
		return(sum);
	}

}