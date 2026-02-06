class PalindromePrimeOrComposite{
	public static void main(String[] args) {
		int num =121;

		boolean isPrime = checkPrime(num);
		boolean isPalindrome = checkPalindrome(num);

		if(isPalindrome && isPrime) System.out.println("Palindrome prime number");
		if(isPalindrome && !isPrime) System.out.println("Palindrome Composite Number");


	}

	public static boolean checkPrime(int num){
		for(int i=2;i<num;i++){
			if(num%i==0){
				return false;
			}
		}
		return true;
	}

	public static boolean checkPalindrome(int num){
		int rev=0;
		int rem=0;
		int temp=num;
		while(temp!=0){
			rem = temp%10;
			rev = (rev*10) + rem;
			temp/=10;
		}

		if(num==rev) return true;
		return false;
	}


}