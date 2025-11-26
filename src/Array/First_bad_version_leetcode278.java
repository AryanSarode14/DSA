package Array;

public class First_bad_version_leetcode278 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static int firstbadversion(int n) {
		int lo = 1;
		int hi = n;
		int ans = 0;
		while (lo <= hi) {
			int mid = lo + (hi - lo) / 2;// formula for alternate of typecasting
			if (isBadVersion(mid) == true) {
				ans = mid;
				hi = mid - 1;
			} else {
				lo = mid + 1;
			}
		}
		return ans;
	}

	private static boolean isBadVersion(int mid) {
		// TODO Auto-generated method stub
		return false;
	}

}
