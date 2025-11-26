package NumberSystemDataTypes;

import java.util.*;

public class oddevensum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int rem;
		int even = 0, odd = 0;
		for (int i = 1; n > 0; i++) {
			rem = n % 10;
			if (i % 2 == 0) {
				even = even + rem;
			} else {
				odd = odd + rem;

			}
			n=n/10;
		}
		System.out.println(odd);
		System.out.println(even);
	}

}
