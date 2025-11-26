package Array;

import java.util.*;

public class find_square_root {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		System.out.println(sqrt(n));
	}

	public static int sqrt(int n) {
		// TODO Auto-generated method stub
		if (n == 1 || n == 0) {
			return n;
		}
		int ans = 0;
		int i=2;
		int j=n;
		while(i<=j) {
			int mid=(i+j)/2;
			if(mid*mid==n) {
				return mid;
			}
			else if(mid*mid<n) {
				i=mid+1;
				ans = mid;
			}
			else {
				j=mid-1;
			}
		}
		return ans;
	}

}
