import java.util.Scanner;
class SpecialNumber{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter number: ");
		int num1 = sc.nextInt();

		int num=num1;

		int digitSum=0;
		int digitProd=1;
		while(num!=0){
			int temp = num%10;
			digitSum+=temp;
			digitProd*=temp;
			num/=10;
		}

		if((digitSum+digitProd)==num1) System.out.println("It is an Special number");
		else System.out.println("It is not an Special number");
	}
}