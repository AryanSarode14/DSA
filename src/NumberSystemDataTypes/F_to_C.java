package NumberSystemDataTypes;

import java.util.Scanner;

public class F_to_C {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int min = sc.nextInt();
		int max = sc.nextInt();
		int step = sc.nextInt();
		double c;
		for (int i = min; i <= max; i += step) {
			c = (double) (5 / 9.0) * (i - 32);
			System.out.println(i + " " + (int) c);

		}

	}

}
