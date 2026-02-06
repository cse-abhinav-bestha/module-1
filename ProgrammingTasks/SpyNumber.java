class SpyNumber{
	public static void main(String[] args) {
		int num = 123;
		int DigitSum=0;
		int DigitProduct=1;

		while(num!=0){
			int temp=num%10;
			DigitSum+=temp;
			DigitProduct*=temp;
			num/=10;
		}

		if(DigitSum==DigitProduct) System.out.println("Yes it is an SpyNumber");
		else System.out.println("No it is not an SpyNumber");
	}
}