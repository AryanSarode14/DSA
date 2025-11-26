package NumberSystemDataTypes;

import java.util.*;

public class reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		 int sum = 0;
		for (int i = 1; n > 0; i++) {
			int rem = n % 10;
			sum = (sum * 10) +rem;
			n = n / 10;
		}
		System.out.println(sum);
	}

}
