package Recursion;

import java.util.*;

public class SubSequence {
	static int count=0;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String ques = sc.next();

		subseq(ques, "");
		System.out.println();
		System.out.println(count);
	}

	private static void subseq(String ques, String ans) {
		// TODO Auto-generated method stub
		if (ques.length() == 0) {
			System.out.print(ans+" ");
			count++;
			return;
		}
		char ch = ques.charAt(0);
		subseq(ques.substring(1), ans);
		subseq(ques.substring(1), ans + ch);

	}

}
