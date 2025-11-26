package Array;

public class Kadens_Algorithm {
																				
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1, 8, 2, 7, -5, -3, 0 };
		int answer = Kadens(arr);
		System.out.println(answer);
		;
	}

	public static int Kadens(int[] arr) {
		int ans=Integer.MIN_VALUE;
		int sum=0;
		for (int i = 0; i < arr.length; i++) {
			sum+=arr[i];
			ans=Math.max(ans, sum);
			if(sum<0) {
				sum=0;
			}
		}
		return ans;
	}

}
