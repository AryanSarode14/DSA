package Array;

public class Maximum_SubArray_Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1, 8, 2, 7, -5, -3, 0 };
		int answer=MaxSum(arr);
		System.out.println(answer);;
	}

	public static int MaxSum(int[] arr) {
		int ans = Integer.MIN_VALUE; 	
		for (int i = 0; i < arr.length; i++) {
			int sum =0;
			for (int j = i; j < arr.length; j++) {
				sum+=arr[j];
				ans=Math.max(ans, sum);
			}
		}
		return ans;
	}

}
