package NumberSystemDataTypes;

import java.util.*;

public class armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int a = n;
		int count = 0;
		int sum = 0;
		while (n > 0) {
			n = n / 10;
			count++;
		}
		n = a;
		while (n > 0) {
			int rem = n % 10;
			sum = (int) (sum + Math.pow(rem, count));
			n = n / 10;
		}
		if (sum == a) {
			System.out.println("true");
		} else {
			System.out.println("false");
		}
	}

}
