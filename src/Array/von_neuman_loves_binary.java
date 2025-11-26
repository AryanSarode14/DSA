package Array;

import java.util.*;

public class von_neuman_loves_binary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		while(n>0) {
			int no = sc.nextInt();
			binary_to_decimal(no);
			n--;
		}
	}

	public static void binary_to_decimal(int no) {
		int rem;
		int sum = 0;
		int  i= 0;
		while (no > 0) {
			rem = no % 10;
			sum += rem * Math.pow(2, i);
			no = no / 10;
			i++;
		}
		System.out.println(sum);
	}

}
