package Array;
public class Best_time_to_buy_and_sell_stock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {7,1,5,3,6,4};
		
		System.out.println(best_time(arr));
	}

	public static int best_time(int[] arr) {
		// TODO Auto-generated method stub
		
		int min_so_far=arr[0];
		int ans=0;
		for (int i = 1; i < arr.length; i++) {
			
			int profit=arr[i]-min_so_far;
			ans=Math.max(ans, profit);
			
			min_so_far=Math.min(min_so_far, arr[i]);
		}
		return ans;
	}

}
