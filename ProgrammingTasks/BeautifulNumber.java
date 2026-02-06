class BeautifulNumber{
	public static void main(String[] args) {
		int num = 1234;
		int EvenDigitCount=0;
		int OddDigitCount=0;

		while(num!=0){
			int temp = num%10;
			if(temp%2==0) EvenDigitCount++;
			else OddDigitCount++;
			num/=10;
		}

		if(EvenDigitCount==OddDigitCount) System.out.println("Yes it is an BeautifulNumber");
		else System.out.println("No it is not an BeautifulNumber");
	}
}