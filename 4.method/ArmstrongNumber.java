class ArmstrongNumber{
	public static void main(String[] args) {
		int num = 153;

		int len=0;
		int temp=num;
		while(temp!=0){
			len++;
			temp/=10;
		}

		temp=num;

		int ans=0;

		while(temp!=0){
			int digit=temp%10;
			int digit2=digit;
			for(int i=1;i<len;i++) digit2*=digit;
			ans+=digit2;
			temp/=10;
		}

		if(ans==num) System.out.println("ArmstrongNumber");
		else System.out.println("No ArmstrongNumber");


	}
}