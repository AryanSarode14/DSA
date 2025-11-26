package NumberSystemDataTypes;

import java.util.*;

public class Nobita_Scored_Good_Marks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		int a;
		int c=0, f=0;
		int[] b=new int[t];
		int[] choc = new int[t];
		int[] fr=new int[t];
		for (int i = 0; i < t; i++) {
				choc[i]=sc.nextInt();
				fr[i]=sc.nextInt();
		}
		for (int i = 0; i < t; i++) {
			
			b[i] = choc[i]%fr[i];
			int minimumreturncandies=Math.min(b[i], fr[i]-b[i]);
			System.out.println(minimumreturncandies);
		}
	}
}
//	public static int calc(int[] arr) {
//		int a=arr[0]/arr[1];
//		return a;
//	}
//
//}
