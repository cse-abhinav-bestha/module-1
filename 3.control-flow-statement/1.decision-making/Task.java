class Task{
	public static void main(String[] args) {
/**
 * Write a java program to design and develop, the java appliaction to achieve the business logic implmentation of as follows:
 * 1, Number verifier System
 * 2, Character Verifier System
 */

		// Number Verifier System

		int n = 0;
		if((n < 0) && (n%2==0)){
			System.out.println(n+" is a Negative and Even Number");
		}
		if((n < 0) && (n%2!=0)){
			System.out.println(n+" is a Negative and Odd Number");
		}
		if(n==0){
			System.out.println(n+" is a Neutral Number");
		}
		if((n > 0) && (n%2==0)){
			System.out.println(n+" is a Postive and Even Number");
		}
		if((n > 0) && (n%2!=0)){
			System.out.println(n+" is a Positive and Odd Number");
		}		


		
}
}