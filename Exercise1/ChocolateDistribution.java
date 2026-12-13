/**
 * Name: Furkan Bozkurt
 * Date: 07.12.2026
 */
package Exercise1;

import java.util.Scanner;
import java.util.Arrays;

public class ChocolateDistribution {

    //Sort the array using Merge Sort
    public static void mergeSort(int[] arr, int left, int right) {

        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    //Merge two sorted parts
    public static void merge(int[] arr, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftArray[i] = arr[left + i];
        }

        for (int j = 0; j < n2; j++) {
            rightArray[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {

            if (leftArray[i] <= rightArray[j]) {
                arr[k] = leftArray[i];
                i++;
            }
            else {
                arr[k] = rightArray[j];
                j++;
            }

            k++;
        }

        //Copy remaining elements
        while  (i < n1) {
            arr[k] = leftArray[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = rightArray[j];
            j++;
            k++;
        }
    }

    //Find packets with minimum difference
    public static int[] findMinDifference(int[] arr, int m) {

        int n = arr.length;

        if (m <= 0 || m > n) {
            return null;
        }

        mergeSort(arr, 0, n - 1);

        int minDifference = Integer.MAX_VALUE;
        int startIndex = 0;

        // Check each group of m packets
        for  (int i = 0; i <= n - m; i++) {

            int difference = arr[i + m - 1] - arr[i];

            if ( difference < minDifference) {
                minDifference = difference;
                startIndex = i;
            }
        }

        int[] selected = new int[m];

        for (int i = 0; i < m; i++) {
            selected[i] = arr[startIndex + i];
        }

        return selected;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter total number of chocolate packets: ");
        int n =  input.nextInt();

        int[] packets = new int[n];

        System.out.println("Enter the chocolates in each packet:");

        for (int i = 0; i < n; i++) {
            packets[i] = input.nextInt();
        }

        System.out.print("Enter number of students: ");
        int m = input.nextInt();

        int[]  selected = findMinDifference(packets, m);

        if (selected == null) {
            System.out.println("Invalid number of students!");
        }
        else {
            System.out.println("Selected packets: " + Arrays.toString(selected));
            System.out.println("Minimum difference: " +
                    (selected[m - 1] - selected[0]));
        }
        

        input.close();
    }
    /*
     * Time Complexity
     * Merge Sort: O(n log n)
     * Merge Sort divides the array into two parts.
     * It has about log n levels.
     * Each level takes O(n) time.
     * Examining consecutive groups: O(n)
     * We check each group one time.
     * Each check takes constant time.
     */
}
