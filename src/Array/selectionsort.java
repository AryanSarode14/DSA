package Array;

public class selectionsort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 2, 5, 4, 3, 6, 1, 7 };
		sort(arr);
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}

	}
	public static void sort(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			int idx=minidx(arr,i);
			int temp=arr[i];
			arr[i]=arr[idx];
			arr[idx]=temp;
		}
	}

	public static int minidx(int[] arr, int i) {
		int mini=i;
		for (int j = i+1; j < arr.length; j++) {
			if(arr[j]<arr[mini]) {
				mini=j;
			}
		}
		return mini;
	}

}
