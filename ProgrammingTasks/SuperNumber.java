class SuperNumber{
	public static void main(String[] args) {
		int num = 1254;
		int EvenDigitSum=0;
		int OddDigitSum=0;

		while(num!=0){
			int temp = num%10;
			if(temp%2==0) EvenDigitSum+=temp;
			else OddDigitSum+=temp;
			num/=10;
		}

		if(EvenDigitSum==OddDigitSum) System.out.println("Yes it is an SpyNumber");
		else System.out.println("No it is not an SpyNumber");

		


	}
}