import java.util.Scanner;
class FactorsOrDivisors{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number to find factos: ");
		int num = sc.nextInt();

		System.out.println("Divisors are: ");
		for(int i=1;i<=num;i++){
			if(num%i==0) System.out.print(i+" ");
		}
	}
}