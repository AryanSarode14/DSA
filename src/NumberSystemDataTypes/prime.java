package NumberSystemDataTypes;

import java.util.*;

public class prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int a = 0;
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				a++;
			}
		}
		if (a == 2) {
			System.out.println("Prime");
		} else {
			System.out.println("Not Prime");
		}
	}

}
