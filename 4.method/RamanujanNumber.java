class RamanujanNumber{
	public static void main(String[] args) {
		int num = 1729;

		int digitSum=0;
		int temp=num;
		while(temp!=0){
			digitSum += (temp%10);
			temp/=10;
		}

		int rev=0;
		temp=digitSum;
		while(temp!=0){
			rev = rev*10+(temp%10);
			temp/=10;
		}

		if(digitSum*rev==num) System.out.println("Ramanujan Number");
		else System.out.println("Not a Ramanujan Number");
	}
}