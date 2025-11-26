package Array;

public class Rotate_array_leetcode189 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
		int k = 3;
		rotatearray(arr, k);
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}

	public static void rotatearray(int[] arr, int k) {
		int n = arr.length;
		k = k % n;
		reversearray(arr, 0, n - 1);
		reversearray(arr, 0, k - 1);
		reversearray(arr, k, n - 1);
	}

	public static void reversearray(int[] arr, int i, int j) {
		while (i < j) {
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			i++;
			j--;
		}

	}
}
