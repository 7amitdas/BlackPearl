package algoexpert.easy;

import java.util.Arrays;

/**
 * Coding Interview Questions Insertion Sort Solution 1
 * {@link} https://www.algoexpert.io/questions/insertion-sort
 * 
 * @author Amit Das
 */
public class InsertionSort1 {

	public static int[] insertionSort(int[] array) {
		// Write your code here.
		int[] sortedArray = new int[array.length];
		for (int i = 0; i < array.length; i++) {
			int currentNum = array[i];
			int j = i - 1;
			while (j >= 0 && currentNum < sortedArray[j]) {
				sortedArray[j + 1] = sortedArray[j];
				j--;
			}
			sortedArray[j + 1] = currentNum;
		}
		return sortedArray;
	}

	public static void main(String[] args) {
		int[] inputArray1 = new int[] { 8, 5, 2, 9, 5, 6, 3 }; // 2, 3, 5, 5, 6, 8, 9
		int[] maxNosArray1 = insertionSort(inputArray1);
		System.out.println(Arrays.toString(maxNosArray1));

		int[] inputArray2 = new int[] { 9, 2, 3, 5, 5, 6, 8, 9 }; // 2, 3, 5, 5, 6, 8, 9, 9
		int[] maxNosArray2 = insertionSort(inputArray2);
		System.out.println(Arrays.toString(maxNosArray2));

		int[] inputArray3 = new int[] {};
		int[] maxNosArray3 = insertionSort(inputArray3);
		System.out.println(Arrays.toString(maxNosArray3));
	}
}