package NumberSystemDataTypes;

import java.util.*;

public class countdigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int a = sc.nextInt();
		int rem, count = 0;
		for (int i = 1; n > 0; i++) {
			rem = n % 10;
			if (rem == a) {
				count++;
			}
			n = n / 10;

		}
		System.out.println(count);
	}

}
