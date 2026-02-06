import java.util.Scanner;
class NumberType{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number to know it's type: ");
		int num = sc.nextInt();

		int tempSum = 0;
		for(int i=1;i<num;i++){
			if(num%i==0) tempSum+=i;
		}
 
		if(tempSum<num) System.out.println("It is an Deficient Number");
		else if(tempSum==num) System.out.println("It is an Perfect Number");
		else System.out.println("It is an Abundant Number");
	}
}