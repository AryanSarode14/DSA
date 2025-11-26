package NumberSystemDataTypes;

import java.util.Scanner;

public class binary_to_decimal_and_check {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
		String binary = sc.next();
		int n = Integer.valueOf(binary);
		int rem;
		int sum = 0;
		int i = 0;
		while (n > 0) {
			rem = n % 10;
			sum += rem * Math.pow(2, i);
			n = n / 10;
			i++;
		}
		boolean ans=check(sum);
		System.out.println(ans);
		}
	}

	public static boolean check(int sum) {
		while (sum > 0) {
			float cal = (float) Math.sqrt(sum);
			if (cal == 2) {
				return true;
			}
			sum=sum/2;
		}
		return false;
	}
}
