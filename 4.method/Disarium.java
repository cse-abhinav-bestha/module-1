class Disarium{
	public static void main(String[] args) {
		int num = 135;

		int count=0;
		int temp=num;
		while(temp!=0){
			count++;
			temp/=10;
		}

		temp=num;
		int digitSum=0;
		while(temp!=0){
			digitSum+= Math.pow(temp%10,count--);
			temp/=10;
		}

		if(digitSum==num) System.out.println("Disarium  Number");
		else System.out.println("Not a Disarium NUmber");
	}
}