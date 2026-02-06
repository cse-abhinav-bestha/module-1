import java.util.Scanner;
class HarshadNumber{
	public static void main(String[] args) {
		System.out.println("Enter a number");
		Scanner sc = new Scanner(System.in);

		int num = sc.nextInt();

		int temp=num;

		int digitSum=0;
		while(temp!=0){
			digitSum+=temp%10;
			temp/=10;
		}

		if(num%digitSum==0) System.out.println("HarshadNumber");
		else System.out.println("No HarshadNumber");
	}
}