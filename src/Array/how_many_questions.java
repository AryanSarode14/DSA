package Array;

import java.util.*;

public class how_many_questions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int count =0;
		for (int i = 0; i < n; i++) {
			int a=sc.nextInt();
			int b=sc.nextInt();
			int c=sc.nextInt();
			
			if(a+b+c>=2) {
				count++;
			}
		}
		System.out.println(count);
	}
}
