package Array;

import java.util.*;

public class Help_Ramu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while (t-- > 0) {
			int c1 = sc.nextInt();
			int c2 = sc.nextInt();
			int c3 = sc.nextInt();
			int c4 = sc.nextInt();

			int n = sc.nextInt();// no of times rickshaw will be used
			int m = sc.nextInt();// no of times cabs will be used

			int[] ai = new int[n];
			int[] bi = new int[m];
			for (int i = 0; i < ai.length; i++) {// rickshaws
				ai[i] = sc.nextInt();
			}
			for (int i = 0; i < bi.length; i++) {// cabs
				bi[i] = sc.nextInt();
			}

			int trc = calculatecost(ai, c1, c2);// total rickshaw cost
			int tcc = calculatecost(bi, c1, c2);// total cab cost

			int orc = Math.min(trc, c3);// optimum rickshaw cost
			int occ = Math.min(tcc, c3);// optimum cab cost

			int tfc = Math.min(orc + occ, c4);// total final cost
			System.out.println(tfc);
		}
	}

	public static int calculatecost(int[] arr, int c1, int c2) {
		int totalcost = 0;
		for (int i = 0; i < arr.length; i++) {
			totalcost += Math.min(arr[i] * c1, c2);
		}
		return totalcost;
	}

}
