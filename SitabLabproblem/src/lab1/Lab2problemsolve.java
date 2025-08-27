package lab1;
import java.util.Scanner;
import javax.swing.JOptionPane;
public final class Lab2problemsolve {

	public static void main(String[] args) {
		       
	            //inputNonString();
		        //BMICalculator();
		        //PROBLEM1();
				//PROBLEM2();
		        //PROBLEM3();
				//PROBLEM4();
				//PROBLEM5();
				//PROBLEM6();
				//PROBLEM7();
				//PROBLEM8();
				PROBLEM9(); 
				//PROBLEM10();
	}
	
	

	
	    public static void BMICalculator() {
	        
	        String weightInput = JOptionPane.showInputDialog("Enter your weight in kilograms:");
	        double weight = Double.parseDouble(weightInput);

	        
	        String heightInput = JOptionPane.showInputDialog("Enter your height in meters:");
	        double height = Double.parseDouble(heightInput);

	        
	        double bmi = calculateBMI(weight, height);

	        
	        JOptionPane.showMessageDialog(null, "Your BMI is: " + bmi);
	    }

	    public static double calculateBMI(double weight, double height) {
	       
	        return weight / (height * height);
	    }

	
	public static void inputNonString() {

		String first=JOptionPane.showInputDialog(null,"Enter first integer",

		"Input first intefer",JOptionPane.QUESTION_MESSAGE);

		int firstNumber = Integer.parseInt(first);

		String second = JOptionPane.showInputDialog (null,

		"Enter second integer", "Input second integer",

		JOptionPane.QUESTION_MESSAGE);

		int secondNumber = Integer.parseInt(second);

		int sum = firstNumber + secondNumber;

		JOptionPane.showMessageDialog(null, firstNumber + " + " +

		secondNumber + " = " + sum, "Result",

		JOptionPane.INFORMATION_MESSAGE);

		}
	public static void PROBLEM1()
	{
	int a, b, c; // ax^2 + bx + c
	double discriminant, root1, root2;
	Scanner scan = new Scanner (System.in);
	System.out.print ("Enter the coefficient of x squared: ");
	a = scan.nextInt();
	System.out.print ("Enter the coefficient of x: ");
	b = scan.nextInt();
	System.out.print ("Enter the constant: ");
	c = scan.nextInt();
	
	discriminant = Math.pow(b, 2) - (4 * a * c);
	root1 = ((-1 * b) + Math.sqrt(discriminant)) / (2 * a);
	root2 = ((-1 * b) - Math.sqrt(discriminant)) / (2 * a);
	System.out.println ("Root #1: " + root1);
	System.out.println ("Root #2: " + root2);
	}
	
	  public static void PROBLEM2() {
	        Scanner scanner = new Scanner(System.in);

	        int positiveCount = 0;
	        int negativeCount = 0;
	        int sum = 0;
	        int inputCount = 0;

	        System.out.println("Enter ten integers:");
	        while (inputCount < 10) {
	            int num = scanner.nextInt();

	            if (num == 8) {
	                break;
	            }

	            if (num > 0) {
	                positiveCount++;
	                sum += num;
	                inputCount++;
	            } else if (num < 0) {
	                negativeCount++;
	                sum += num;
	                inputCount++;
	            }
	        }

	        double average = (double) sum / inputCount;

	        System.out.println("Positive values: " + positiveCount);
	        System.out.println("Negative values: " + negativeCount);
	        System.out.println("Total: " + sum);
	        System.out.println("Average: " + average);

	        scanner.close();
	    }
	  
	  public static void PROBLEM3(){
	       
	        String input1 = JOptionPane.showInputDialog("Enter the first positive integer:");
	        int n1 = Integer.parseInt(input1);

	      
	        String input2 = JOptionPane.showInputDialog("Enter the second positive integer:");
	        int n2 = Integer.parseInt(input2);

	       
	        int gcd = findGCD(n1, n2);

	       
	        JOptionPane.showMessageDialog(null, "The GCD of " + n1 + " and " + n2 + " is: " + gcd);
	    }

	    private static int findGCD(int n1, int n2) {
	        int d = Math.min(n1, n2);

	        
	        for (int i = d; i >= 1; i--) {
	            if (n1 % i == 0 && n2 % i == 0) {
	                return i;  // Found the GCD
	            }
	        }

	        return 1; 
	    }
	

	 public static void PROBLEM4() {
	        Scanner scanner = new Scanner(System.in);

	        System.out.print("Enter the total number of students: ");
	        int totalStudents = scanner.nextInt();

	        int[] scores = new int[totalStudents];
	        int bestScore = 0;

	        for (int i = 0; i < totalStudents; i++) {
	            System.out.print("Enter the score for student " + (i + 1) + ": ");
	            scores[i] = scanner.nextInt();

	            if (scores[i] > bestScore) {
	                bestScore = scores[i];
	            }
	        }
	        System.out.println("\nGrades assigned based on the scheme:");
	        for (int i = 0; i < totalStudents; i++) {
	            char grade;

	            if (scores[i] >= bestScore - 10) {
	                grade = 'A';
	            } else if (scores[i] >= bestScore - 20) {
	                grade = 'B';
	            } else if (scores[i] >= bestScore - 30) {
	                grade = 'C';
	            } else if (scores[i] >= bestScore - 40) {
	                grade = 'D';
	            } else {
	                grade = 'F';
	            }

	            System.out.println("Student " + (i + 1) + ": Score = " + scores[i] + ", Grade = " + grade);
	        }
	    }
	 public static void PROBLEM5() {
	        int[] occurrences = new int[101];  // Array to store occurrences (index 0 unused)

	        Scanner scanner = new Scanner(System.in);
	        System.out.println("Enter integers between 1 and 100 (end with 0):");

	        int number;
	        do {
	            number = scanner.nextInt();

	            if (number >= 1 && number <= 100) {
	                occurrences[number]++;
	            }
	        } while (number != 0);

	        System.out.println("Occurrences of each number:");
	        for (int i = 1; i <= 100; i++) {
	            if (occurrences[i] > 0) {
	                System.out.println(i + " occurs " + occurrences[i] + " time(s)");
	            }
	        }
	    }
	 public static void PROBLEM6() {
	       
	        String rateInput = JOptionPane.showInputDialog("Enter the exchange rate from USD to BDT:");
	        double exchangeRate = Double.parseDouble(rateInput);

	       
	        String conversionTypeInput = JOptionPane.showInputDialog("Enter 1 to convert from USD to BDT, or 2 to convert from BDT to USD:");
	        int conversionType = Integer.parseInt(conversionTypeInput);

	       
	        if (conversionType == 1) {
	            
	            String usdInput = JOptionPane.showInputDialog("Enter the amount in USD:");
	            double usdAmount = Double.parseDouble(usdInput);
	            double bdtAmount = usdAmount * exchangeRate;
	            JOptionPane.showMessageDialog(null, usdAmount + " USD = " + bdtAmount + " BDT");
	        } else if (conversionType == 2) {
	           
	            String bdtInput = JOptionPane.showInputDialog("Enter the amount in BDT:");
	            double bdtAmount = Double.parseDouble(bdtInput);
	            double usdAmount = bdtAmount / exchangeRate;
	            JOptionPane.showMessageDialog(null, bdtAmount + " BDT = " + usdAmount + " USD");
	        } else {
	           
	            JOptionPane.showMessageDialog(null, "Invalid conversion type. Please try again.");
	        }
	    }
	 public static void PROBLEM7(){
	        Scanner scanner = new Scanner(System.in);

	        
	        System.out.print("Enter the center of the circle (p q): ");
	        double centerX = scanner.nextDouble();
	        double centerY = scanner.nextDouble();
	        System.out.print("Enter the radius of the circle (r): ");
	        double radius = scanner.nextDouble();

	        
	        System.out.print("Enter a point (x y): ");
	        double pointX = scanner.nextDouble();
	        double pointY = scanner.nextDouble();

	        
	        double distance = Math.sqrt(Math.pow(pointX - centerX, 2) + Math.pow(pointY - centerY, 2));

	        
	        if (distance <= radius) {
	            System.out.println("The point (" + pointX + ", " + pointY + ") is inside the circle.");
	        } else {
	            System.out.println("The point (" + pointX + ", " + pointY + ") is outside the circle.");
	        }
	    }
	 public static void PROBLEM8() {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter a string: ");
	        String input = scanner.nextLine();
	        
	        if (isPalindrome(input)) {
	            System.out.println("The string is a palindrome.");
	        } else {
	            System.out.println("The string is not a palindrome.");
	        }
	    }
	    
	    public static boolean isPalindrome(String str) {
	        int length = str.length();
	        for (int i = 0; i < length / 2; i++) {
	            if (str.charAt(i) != str.charAt(length - 1 - i)) {
	                return false;
	            }
	        }
	        return true;
	    }
	    public static void PROBLEM9() {
	        int[] numbers = new int[10]; 
	        int count = 0; 
	        
	        Scanner scanner = new Scanner(System.in);
	        
	        System.out.println("Enter ten numbers:");
	        
	        for (int i = 0; i < 10; i++) {
	            int num = scanner.nextInt();
	            
	            
	            boolean isDistinct = true;
	            for (int j = 0; j < count; j++) {
	                if (num == numbers[j]) {
	                    isDistinct = false;
	                    break;
	                }
	            }
	            
	            
	            if (isDistinct) {
	                numbers[count] = num;
	                count++;
	            }
	        }
	        
	       
	        System.out.println("Number of distinct numbers: " + count);
	        
	       
	        System.out.print("Distinct numbers: ");
	        for (int i = 0; i < count; i++) {
	            System.out.print(numbers[i] + " ");
	        }
	        
	        scanner.close();
	    }
	}
	




	
