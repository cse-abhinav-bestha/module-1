class AutobuigraphicalNumber{
	public static void main(String[] args) {
		int num = 2020;
		int temp_sum=0;
		int count =0;
		while(num!=0){
			temp_sum+=num%10;
			count++;
			num/=10;
		}

		if(temp_sum==count) System.out.println("Yes it is an AutobuigraphicalNumber");
		else System.out.println("No it is not an AutobuigraphicalNumber");
	}
}