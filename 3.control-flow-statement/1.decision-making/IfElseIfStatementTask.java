class IfElseIfStatementTask{
	public static void main(String[] args) {
		char signal = 'y';
		if((signal == 'R') || (signal== 'r')){
			System.out.println("Please Stop! Have Some Patience!");
		}
		else if((signal == 'Y') || (signal== 'y')){
			System.out.println("Please Get set Ready! Have Some Excitement!");
		}
		else if((signal == 'G') || (signal== 'g')){
			System.out.println("Please Get Lost! Have Some Ethics!");
		}
		else{
			System.out.println("Do Whatever You Want!");
		}
}

}