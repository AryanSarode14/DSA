package TCS_CODEVITA;

import java.util.*;

public class bubble {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int ascSwaps = sortAscending(arr.clone());
        int descSwaps = sortDescending(arr.clone());
        
        System.out.println(Math.min(ascSwaps, descSwaps));
    }

    public static int sortAscending(int[] arr) {
        int swaps = 0;
        for (int turn = 1; turn < arr.length; turn++) {
            for (int i = 0; i < arr.length - turn; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swaps++;
                }
            }
        }
        return swaps;
    }

    public static int sortDescending(int[] arr) {
        int swaps = 0;
        for (int turn = 1; turn < arr.length; turn++) {
            for (int i = 0; i < arr.length - turn; i++) {
                if (arr[i] < arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swaps++;
                }
            }
        }
        return swaps;
    }
}
