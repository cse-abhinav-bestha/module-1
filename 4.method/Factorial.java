class Factorial{
	public static void main(String[] args) {
		int num = 5;

		int prod = 1;

		for(int i=1;i<=num;i++){
			prod*=i;
		}

		System.out.println(prod);
	}
}