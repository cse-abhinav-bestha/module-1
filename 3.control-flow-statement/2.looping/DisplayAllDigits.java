class DisplayAllDigits{
	public static void main(String[] args) {
		int num = 12345;
		
		while(num!=0){
			int digit = num%10;
			System.out.println(digit);
			num/=10;
		}
	}
}


/**
 * Write a java program to design and develop the java application to achieve the business logic implementaiton of as follows:
 * 1, Autobiographical Number (Digit count = Digit sum) 2020
 * 2, Spy Number (Digit sum = Digit Product) 123
 * 3, Beautiful Number (Even digit numbers count = Odd Digit numbers count) 1234
 * 4, Super Number (Even Digit sum = Odd Digit sum) 1254
 */ 