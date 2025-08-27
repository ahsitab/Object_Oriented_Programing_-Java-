package lab1;
import java.util.Scanner;
public class Lab1ProblemSolve {

	public static void main(String[] args) {
		Helloworld();
		ReadInput();
		PROBLEM1();
		PROBLEM2();
        PROBLEM3();
		PROBLEM4();
		PROBLEM5();
		PROBLEM6();
		PROBLEM7();
		PROBLEM8();
		PROBLEM9(); 
		PROBLEM10();
	}
	public static void Helloworld(){
		System.out.println("Hello World");
		}
	public static void ReadInput(){
		Scanner input = new Scanner (System.in);
		System.out.println("Enter your name: ");
		String name = input.next();
		System.out.println("Enter your age: ");
		int age = input.nextInt();
		System.out.println("Enter your CGPA: ");
		double cgpa = input.nextDouble();
		System.out.println("Enter your department: ");
		input.nextLine();
		String department = input.nextLine();
		System.out.printf("Your Name: %s\n", name);
		System.out.printf("Your Age: %d\n", age);
		System.out.printf("Your CGPA: %f\n", cgpa);
		System.out.printf("Your Deparmtent: %s\n", department);
		} 
	public static void PROBLEM1(){
		System.out.println("WELCVOME TO JAVA");
		System.out.println("WELCOME TO CSE");
		System.out.println("PROGRAMING IS RUN");
}
	public static void PROBLEM2(){
		System.out.println("WELCVOME TO JAVA");
		System.out.println("WELCVOME TO JAVA");
		System.out.println("WELCVOME TO JAVA");
		System.out.println("WELCVOME TO JAVA");
		System.out.println("WELCVOME TO JAVA");
}
	public static void PROBLEM3(){
		double redius=5.5;
		double perameter=2 * 3.1416 * redius;
		double area=3.1416* redius * redius;
		System.out.println("Perameter is:"+perameter);
		System.out.println("Area is:"+area);
	}
	public static void PROBLEM4() {
		Scanner input = new Scanner (System.in);
		System.out.println("Enter the radius");
		double redius=input.nextDouble();
		double perameter=2 * 3.1416 * redius;
		double area=3.1416* redius * redius;
		System.out.println("Perameter is:"+perameter);
		System.out.println("Area is:"+area);
		
}
	public static void PROBLEM5() {
		Scanner input = new Scanner(System.in);
		double minute =45;
		double  hour1 = minute/60;
		double second =30;
		double  hour2 = second/3600;
		double hour = hour1+hour2;
		double km =14; 
		double miles = km/1.6;
		double average= miles/hour;
		System.out.println("Average is "+average);
		
		
		
}
	
	public static void PROBLEM6() {
		Scanner input= new Scanner(System.in);
		System.out.println("Enter time in minutes=");
		double minute=input.nextDouble();
		double hour1=minute/60;
		System.out.println("Enter time in seconds=");
		double second=input.nextDouble();
		double hour2=second/3600;
		double hour=hour1+hour2;
		System.out.println("Enter distance in km=");
		double km=input.nextDouble();
		double miles=km/1.6;
		double average=miles/hour;
		System.out.println("Average="+average);
		}
	public static void PROBLEM7() {
		Scanner input= new Scanner(System.in);
		System.out.println("Enter temperature in celsius");
		double celsius=input.nextDouble();
		double fahrenheit=(9/5)*celsius+32;
		System.out.println("Fehrenheit="+fahrenheit);

		}
	public static void PROBLEM8() {
		Scanner input= new Scanner(System.in);
		System.out.println("Enter a number=");
		int number=input.nextInt();
		if(number%2==0 || number%3==0 )
		System.out.println("True");
		else
		System.out.print("False");
		}
	public static void PROBLEM9() {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter the number of minutes: ");
        long minutes = input.nextLong();
        
        long minutesPerYear = 60 * 24 * 365;
        long years = minutes / minutesPerYear;
        long days = (minutes % minutesPerYear) / (60 * 24);
        
        System.out.println(minutes + " minutes is  " + years + " years and " + days + " days.");
    }
	 public static void PROBLEM10() {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter an integer: ");
	        int number = scanner.nextInt();

	        int sum = calculateSumOfDigits(number);
	        System.out.println("Sum of digits: " + sum);
	    }

	    private static int calculateSumOfDigits(int number) {
	        int sum = 0;
	        while (number != 0) {
	            int digit = number % 10;
	            sum += digit;
	            number /= 10;
	        }
	        return sum;
	    }
	}

