package com.interview.preparation.algorithms.sorting;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Problem: Sort Colors
 * Difficulty: Medium
 *
 * Description:
 * Given an integer n and an array nums of n integers
 * containing only 0, 1, and 2, sort the array in-place
 * in ascending order without using built-in sorting methods.
 *
 * Input:
 * - n: array size.
 * - nums: n space-separated integers.
 *
 * Output:
 * - The sorted array.
 *
 * Example 1:
 * Input: n = 6, nums = [2, 0, 2, 1, 1, 0]
 * Output: [0, 0, 1, 1, 2, 2]
 *
 * Example 2:
 * Input: n = 3, nums = [2, 0, 1]
 * Output: [0, 1, 2]
 *
 * Constraints:
 * - 1 <= n <= 300
 * - nums.length == n
 * - 0 <= nums[i] <= 2
 *
 * Algorithm: Selection Sort
 * Time Complexity: O(n^2)
 * Space Complexity: O(1)
 */
public class SortColors {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int n = readSize(scanner);
            int[] nums = readArray(scanner, n);
            sortColors(nums);
            printArray(nums);
        }
    }

    private static int readSize(Scanner scanner) {
        System.out.print("Enter array size: ");
        return scanner.nextInt();
    }

    private static int[] readArray(Scanner scanner, int n) {
        int[] nums = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = scanner.nextInt();
        }

        return nums;
    }

    public static void sortColors(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                swapElements(nums, i, minIndex);
            }
        }
    }

    private static void swapElements(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static void printArray(int[] nums) {
        System.out.println("Result: " + Arrays.toString(nums));
    }
}