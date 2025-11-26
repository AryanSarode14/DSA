package NumberSystemDataTypes;

import java.util.*;

public class inverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum = 0;
		int rem;
		int a = 0;
		for (int i = 1; n > 0; i++) {
			rem = n % 10;
			sum += i * Math.pow(10, rem);
			n = n / 10;
		}
		sum = sum / 10;
		System.out.println(sum);
	}

}
