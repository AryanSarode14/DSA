package NumberSystemDataTypes;

import java.util.*;

public class shopping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		int m, n;
		while (t-- > 0) {
			m = sc.nextInt();
			n = sc.nextInt();

			int ayush = 1;
			int harshit = 2;
			while (true) {
				if (ayush <= m) {
					m = m - ayush;
					ayush += 2;
				} else {
					System.out.println("Harshit");
					break;
				}
				if (harshit <= n) {
					n = n - harshit;
					harshit += 2;
				} else {
					System.out.println("Aayush");
					break;
				}

			}

		}
	}

}
