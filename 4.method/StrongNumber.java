class StrongNumber{
	public static int fact(int n){
		int mul = 1;
		for(int i=1;i<=n;++i){
			mul *= i;
		}
		return mul;
	}
	public static void main(String[] args) {
		int n = 145;
		int temp = n;
		int sum = 0;
		while(temp!=0){
			int digit = temp%10;
			sum += fact(digit);
			temp /= 10;
		}
		if(sum==n){
			System.out.println("Strong Number");
		}else{
			System.out.println("not a Strong Number");
		}
	}
}