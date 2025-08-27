package lab1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.Scanner;
public class classworklab4 {
	
	 

	public static void main(String[] args) {
		
		         //bubbleSort();
		         //SelectionSort();
		         //LinearSearch();
		         BinarySearch();
		         
		         
		         
		         
	}
	
	//PROBLEM---------BUBBLESORT------------------------
	 public static void bubbleSort() {
		 int  [] a = {12,3,5,8,6};
		    for(int i=0;i<=a.length-2;i++) {
		          for(int j=a.length-1;j>=i+1;j--) {
		             if(a[j]<a[j-1]) {
		              int temp =a[j];
		              a[j]=a[j-1];
		              a[j-1]=temp;

		 }
		}
	}
		 for(int item:a) {
		 System.out.print(item+ " ");
		 }
	}
	 
	 //problem---selectionshort-------------------------------
	 
	 public static void SelectionSort() {

		 int[] a = {12, 3, 5, 8, 6};

		 for(int i = 0 ; i <= a.length - 2 ; i++) {
		        int minIndex = i;
		           int minValue = a[i];

		 for(int j = i+1 ; j <= a.length -1 ; j++) {
		          if(minValue > a[j]) {
		             minValue = a[j];
		               minIndex = j;
		 }
	}
		   if(i != minIndex) {
		     int temp = a[i];
		        a[i] = a[minIndex];
		          a[minIndex] = temp;
		 }
	}
		 for(int item:a) {
		      System.out.println(item+ " ");
		 }
	 }
	 
	 //--------BinarySearch---------------------------------
	 
	 public static int binarySearch(int[] arr, int n, int value) {
	        int low = 0;
	        int high = n - 1;

	        while (low <= high) {
	            int mid = low + (high - low) / 2; // This avoids integer overflow

	            if (arr[mid] == value) {
	                return mid;
	            } else if (arr[mid] < value) {
	                low = mid + 1;
	            } else {
	                high = mid - 1;
	            }
	        }

	        return -1;
	    }

	    public static void BinarySearch() {
	        int[] arr = {2, 5, 8, 12, 16, 23, 38, 45, 56, 72, 91};
	        int n = arr.length;
	        int valueToFind = 91;

	        int result = binarySearch(arr, n, valueToFind);

	        if (result != -1) {
	            System.out.println("Element found at index: " + result);
	        } else {
	            System.out.println("Element not found in the array.");
	        }
	    }
	



	    
	    //Linearseaerch----------problem -------solve-------
	    
	    public static int binarySearch(int[] arr, int n, int target) {
	        int left = 0;
	        int right = n - 1;

	        while (left <= right) {
	            int mid = left + (right - left) / 2;

	            if (arr[mid] == target) {
	                return mid;
	            } else if (arr[mid] < target) {
	                left = mid + 1;
	            } else {
	                right = mid - 1;
	            }
	        }

	        return -1;
	    }

	    public static void LinearSearch() {
	        int[] arr = {2, 4, 6, 8, 10, 12, 14, 16};
	        int n = arr.length;
	        int target = 10;

	        int index = binarySearch(arr, n, target);

	        if (index != -1) {
	            System.out.println("Element found at index: " + index);
	        } else {
	            System.out.println("Element not found in the array.");
	        }
	    }
	    
	    
	}