class PrimeOrComposite{
	public static void main(String[] args) {
		int num = 5;

		boolean check = false;

		for(int i=2;i<num;i++){
			if(num%i==0){
				check = true;
				break;
			}
		}

		if(check) System.out.println("Composite Number");
		else System.out.println("Prime Number");

		
	}
}