package Array;

import java.util.*;

public class Maximum_circular_sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while (t-- > 0) {
			int n = sc.nextInt();
			int[] arr = new int[n];
			for (int i = 0; i < arr.length; i++) {
				arr[i] = sc.nextInt();
			}
			System.out.println(kadens(arr));
		}
	}

	public static int kadens(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			arr[i] *= -1;
		}
		int sum = 0;

		int maxsum = Integer.MIN_VALUE;
		int max = 0;


		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];

			max += arr[i];
			maxsum = Math.max(maxsum, max);
			if (max < 0) {
				max = 0;
			}
		}
		int final_ans = (-(sum - maxsum));
		return final_ans;

	}
}
