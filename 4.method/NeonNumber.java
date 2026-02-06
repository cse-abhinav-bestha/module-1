import java.util.Scanner;
class NeonNumber{
	public static void main(String[] args) {
		System.out.println("Enter a number");
		Scanner sc = new Scanner(System.in);

		int num = sc.nextInt();

		int temp=num*num;

		int digitSum=0;
		while(temp!=0){
			digitSum+=temp%10;
			temp/=10;
		}

		if(num == digitSum) System.out.println("NeonNumber");
		else System.out.println("No NeonNumber");
	}
}