import java.util.Scanner;
class Calculator{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to Calculator");
		while(true){
			System.out.println("Select your Choice:");
			System.out.println("1. Addition");
			System.out.println("2. Subtraction");
			System.out.println("3. Multiplication");
			System.out.println("4. Division");
			System.out.println("5. Exit");

			System.out.println("Enter your choice: ");
	
			int choice = sc.nextInt();

			if(choice==5) break;

			System.out.println("Enter first number: ");
			int num1 = sc.nextInt();
			System.out.println("Enter second number");
			int num2 = sc.nextInt();

			System.out.println("Result for the selected operation: ");

			switch(choice){
				case 1: 
					System.out.print(Math.addExact(num1,num2));
					break;
				case 2:
					System.out.print(Math.subtractExact(num1,num2));
					break;
				case 3:
					System.out.print(Math.multiplyExact(num1,num2));
					break;
				case 4:
					System.out.print(Math.floorDiv(num1,num2));
					break;
				default:
					System.out.println("Invalid Choice");

			}
		}
	}
}