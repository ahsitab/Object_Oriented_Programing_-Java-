package lab1;

import java.util.Scanner;
import java.util.Arrays;
import java.util.*;
public class labprb3solve {

	public static void main(String[] args) {
		//arrayTrvs();
		//LotteryGame();
		//TutionFee();
		//removeDuplicates();
		//PositiveInt();
		//FibonacciSequence();
		//ArrayReversal() ;
		//RockPaperScissorsGame();
		//SmallestElementIndex();
		ElementDuplicate();
	}
		 public static void arrayTrvs() {
		    	int[] arr =new int[10];
		    	for (int i=0;i<arr.length;i++) {
		    		int randomNumber=(int) Math.random()*100;
		    		arr[i]=randomNumber;
		    	}

		    	for(int i=0;i<arr.length;i++) {

		    		System.out.print(arr[i]+" ");

		    	}		    	
		    	
		 }

		 //PROBLEM--1 SOLUTION-----------------------------------------------
		 
		     public static void LotteryGame() {
		         int lottery = Lotterygen();
		         int user = getUser();
		         int prize = calculatePrize(lottery, user);
		         displayResult(lottery, user, prize);
		     }

		     public static int Lotterygen() {
		         return (int) (Math.random() * 100);
		     }

		     public static int getUser() {
		         Scanner scanner = new Scanner(System.in);
		         int input;
		         do {
		             System.out.print("Enter a two-digit number (between 10 and 99): ");
		             input = scanner.nextInt();
		         } while (input < 10 || input > 99);
		         return input;
		     }

		     public static int calculatePrize(int lottery, int user) {
		         int prize = 0;
		         if (lottery == user) {
		             prize = 10000;
		         } else if ((lottery % 10 == user % 10) && (lottery / 10 == user / 10)) {
		             prize = 3000;
		         } else if ((lottery % 10 == user % 10) || (lottery / 10 == user % 10) || 
		                    (lottery % 10 == user / 10) || (lottery / 10 == user / 10)) {
		             prize = 1000;
		         }
		         return prize;
		     }

		     public static void displayResult(int lottery, int user, int prize) {
		         System.out.println("Lottery number: " + lottery);
		         System.out.println("Your number: " + user);
		         if (prize == 10000) {
		             System.out.println("Congratulations! You win $10,000!");
		         } else if (prize == 3000) {
		             System.out.println("Congratulations! You win $3,000!");
		         } else if (prize == 1000) {
		             System.out.println("Congratulations! You win $1,000!");
		         } else {
		             System.out.println("Sorry, you did not win any prize.");
		         }
		     }
		     
		     // PROBLEM--2 SOLUTION  -----------------------------
		     
		     public static void TutionFee() {
		         Scanner scanner = new Scanner(System.in);
		         System.out.print("Enter the number of years: ");
		         int n = scanner.nextInt();

		         double tuition = 10000;
		         double totalCost = 0;

		         for (int i = 1; i <= n; i++) {
		             tuition = tuition * 1.05;
		             totalCost += tuition;
		         }

		         System.out.println("Tuition after " + n + " years: $" + tuition);
		         System.out.println("Total cost of four years' $" + totalCost);
		     }
		     
		     //PROBLEM--3 SOLUTION  ----------------------------------------
		     
		     public static void removeDuplicates() {
		    	 
		        	 int nums[] = {20, 20, 30, 40, 50, 50, 50};  

		     		System.out.println("Original array length: "+nums.length);

		     		System.out.print("Array elements are: ");

		            for (int i = 0; i < nums.length; i++)

		             {

		                 System.out.print(nums[i]+" ");

		             }

		     		System.out.println("\nThe new length of the array is: "+array_sort(nums));

		     			

		         }

		         

		         public static int array_sort(int[] nums) {

		              int index = 1;

		             for (int i = 1; i < nums.length; i++) {

		                 if (nums[i] != nums[index-1])

		                     nums[index++] = nums[i];

		             }
		     	  return index;

		         }
		         
		         //PROBLEM--4 SOLUTION  ------------------------------------------
		         
		         public static void PositiveInt() {

		        	 int [] nums = new int[]{3, -2, 1, 2, 3, -6, 9, -8, -5};

		        	 for (int i = 0; i < nums.length; i++){

		        	     if(nums[i] < 0) {

		        	         System.out.print(nums[i] + " ");

		        	     }

		        	 }

		        	 for (int i = 0; i < nums.length; i++){

		        	     if(nums[i] > 0) {

		        	         System.out.print(nums[i] + " ");

		        	     }

		        	 }

		         }
		        
		         
		        //PROBLEM--5 SOLUTION  -----------------------------------
		         
		        	    public static void FibonacciSequence()  {
		        	        Scanner input = new Scanner(System.in);
		        	        System.out.print("Enter the number of Fibonacci sequence elements to print: ");
		        	        int n = input.nextInt();
		        	        
		        	        if (n <= 0) {
		        	            System.out.println("Invalid input. Please enter a positive integer.");
		        	            return;
		        	        }

		        	        int[] fibArray = new int[n];
		        	        fibArray[0] = 0;
		        	        fibArray[1] = 1;

		        	        int i = 2;
		        	        while (i < n) {
		        	            fibArray[i] = fibArray[i - 1] + fibArray[i - 2];
		        	            i++;
		        	        }

		        	        for (int j = 0; j < n; j++) {
		        	            System.out.print(fibArray[j]);
		        	            if (j < n - 1) {
		        	                System.out.print(", ");
		        	            }
		        	        }

		        	       
		        	    }
		        	    
		        	  //PROBLEM--7 SOLUTION ----------------------------  

		        	        public static void ArrayReversal() {
		        	            Scanner scanner = new Scanner(System.in);
		        	            int[] numbers = new int[10];

		        	            System.out.println("Enter ten numbers:");
		        	            for (int i = 0; i < 10; i++) {
		        	                numbers[i] = scanner.nextInt();
		        	            }

		        	            reverseArray(numbers);

		        	            System.out.println("Reversed numbers:");
		        	            for (int number : numbers) {
		        	                System.out.print(number + " ");
		        	            }
		        	        }

		        	        public static void reverseArray(int[] arr) {
		        	            int length = arr.length;
		        	            int[] reversed = new int[length];
		        	            for (int i = 0; i < length; i++) {
		        	                reversed[i] = arr[length - i - 1];
		        	            }
		        	            System.arraycopy(reversed, 0, arr, 0, length);
		        	        }
		        	       
		        	        
		        	        //PROBLEM--9 SOLUTION------------------------------  
		        	        
		        	            public static void RockPaperScissorsGame() {
		        	                Scanner scanner = new Scanner(System.in);

		        	                int computerChoice = (int) (Math.random() * 3);

		        	                System.out.print("Enter 0 for scissor, 1 for rock, or 2 for paper: ");
		        	                int userChoice = scanner.nextInt();

		        	                System.out.print("Computer chose: ");
		        	                switch (computerChoice) {
		        	                    case 0:
		        	                        System.out.println("scissor");
		        	                        break;
		        	                    case 1:
		        	                        System.out.println("rock");
		        	                        break;
		        	                    case 2:
		        	                        System.out.println("paper");
		        	                        break;
		        	                    default:
		        	                        System.out.println("Invalid choice");
		        	                        scanner.close();
		        	                        return;
		        	                }

		        	                if (userChoice == computerChoice) {
		        	                    System.out.println("It's a draw!");
		        	                } else if ((userChoice == 0 && computerChoice == 2) ||
		        	                           (userChoice == 1 && computerChoice == 0) ||
		        	                           (userChoice == 2 && computerChoice == 1)) {
		        	                    System.out.println("Congratulations! You win!");
		        	                } else {
		        	                    System.out.println("Sorry, you lose.");
		        	                }

		        	            }
		        	            
		        	            //PROBLEM--6 SOLUTION----------------------------
		        	            public static void SmallestElementIndex() {
		        	                Scanner scanner = new Scanner(System.in);
		        	                double[] numbers = new double[100];
		        	                int count = 0;

		        	                System.out.println("Enter up to 100 numbers (-1 to stop):");

		        	                double input = scanner.nextDouble();
		        	                while (input != -1 && count < 100) {
		        	                    numbers[count] = input;
		        	                    count++;
		        	                    input = scanner.nextDouble();
		        	                }

		        	                int index = indexOfSmallestElement(numbers);
		        	                System.out.println("The index of the smallest element is: " + index);

		        	                scanner.close();
		        	            }

		        	            public static int indexOfSmallestElement(double[] array) {
		        	                if (array == null || array.length == 0) {
		        	                    throw new IllegalArgumentException("Array cannot be null or empty.");
		        	                }

		        	                int minIndex = 0;
		        	                for (int i = 1; i < array.length; i++) {
		        	                    if (array[i] < array[minIndex]) {
		        	                        minIndex = i;
		        	                    }
		        	                }

		        	                return minIndex;
		        	            }
		        	            
		        	           // PROLEM--8 SOLUTION 
		        	            
		        	            public static int[] eliminateDuplicates(int[] list) {
		        	                Set<Integer> uniqueSet = new LinkedHashSet<>();
		        	                for (int num : list) {
		        	                    uniqueSet.add(num);
		        	                }
		        	                
		        	                int[] uniqueArray = new int[uniqueSet.size()];
		        	                int index = 0;
		        	                for (int num : uniqueSet) {
		        	                    uniqueArray[index++] = num;
		        	                }
		        	                
		        	                return uniqueArray;
		        	            }
		        	            
		        	            public static void ElementDuplicate(){
		        	                Scanner scanner = new Scanner(System.in);
		        	                int[] inputArray = new int[10];

		        	                System.out.println("Enter ten integers:");

		        	                for (int i = 0; i < 10; i++) {
		        	                    inputArray[i] = scanner.nextInt();
		        	                }

		        	                int[] result = eliminateDuplicates(inputArray);

		        	                System.out.println("Result after eliminating duplicates:");
		        	                for (int num : result) {
		        	                    System.out.print(num + " ");
		        	                }
		        	            }
		        	        }

