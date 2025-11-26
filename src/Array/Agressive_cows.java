package Array;

import java.util.*;

public class Agressive_cows {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			int s=sc.nextInt(); //stalls
			int cows=sc.nextInt();//cows
			int[] stall=new int[s];
			for (int i = 0; i < stall.length; i++) {
				stall[i]=sc.nextInt();
			}
			
			Arrays.sort(stall);
			System.out.println(largest_min_dis(stall,cows));
		}
		
	}

	public static int largest_min_dis(int[] stall, int cows) {
		// TODO Auto-generated method stub
		int lo=0;
		int hi=stall[stall.length-1]-stall[0];
		int ans=0;
		while(lo<=hi) {
			int mid=(lo+hi)/2;
			if(isitposs(stall,cows,mid)) {
				ans=mid;
				lo=mid+1;
			}
			else {
				hi=mid-1;
			}
		}
		return ans;
	}

	public static boolean isitposs(int[] stall, int cows, int mid) {
		// TODO Auto-generated method stub
		int c=1;
		int pos=stall[0];
		for (int i = 1; i < stall.length; i++) {
			if((stall[i]-pos)>=mid) {
				c++;
				pos=stall[i];
			}
			if(c==cows) {
				return true;
			}
		}
		return false;
	}
}