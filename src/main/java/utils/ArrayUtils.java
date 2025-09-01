package utils;

import java.util.*;

public class ArrayUtils {
    
    public static void printArray(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }
    
    public static void printArray(String[] arr) {
        System.out.println(Arrays.toString(arr));
    }
    
    public static void print2DArray(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
    
    public static int[] createArray(int... values) {
        return values;
    }
    
    public static int[][] create2DArray(int[]... rows) {
        return rows;
    }
    
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    public static int findMax(int[] arr) {
        return Arrays.stream(arr).max().orElse(Integer.MIN_VALUE);
    }
    
    public static int findMin(int[] arr) {
        return Arrays.stream(arr).min().orElse(Integer.MAX_VALUE);
    }
    
    public static int[] copyArray(int[] arr) {
        return Arrays.copyOf(arr, arr.length);
    }
    
    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i-1]) return false;
        }
        return true;
    }
    
    public static void reverse(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            swap(arr, left++, right--);
        }
    }
}