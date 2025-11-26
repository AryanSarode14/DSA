package NumberSystemDataTypes;

import java.util.*;

public class armttrongrange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		for (int i = n1; i <= n2; i++) {
			int count = 0;
			int sum = 0;
			int a =i;
			int temp = i;
			while (temp > 0) {
				temp = temp / 10;
				count++;
			}
			temp = i;
			while (temp > 0) {
				int rem = temp % 10;
				sum = (int) (sum + Math.pow(rem, count));
				temp = temp / 10;
			}
			if (sum == a) {
				System.out.println(i);
			}
		}
	}

}
