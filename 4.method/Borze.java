import java.util.Scanner;
public class Borze{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String str = sc.nextLine();

		String ans="";

		for(int i=0;i<str.length();i++){
			char ch = str.charAt(i);
			if(ch=='.'){
				ans+="0";
			}
			else if(ch=='-'){
				if((i+1<str.length()) && str.charAt(i+1)=='.') {
					ans+="1";
					i++;
				}
				else if((i+1<str.length()) && str.charAt(i+1)=='-') {
					ans+="2";
					i++;
				}
			}
		}
		System.out.println(ans);
		sc.close();
	}
}