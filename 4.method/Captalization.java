import java.util.Scanner;
public class Captalization{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String str = sc.nextLine();

		char ch = str.charAt(0);

		String ans="";

		ans+=ch;
		ans=ans.toUpperCase();
		ans += str.substring(1);
		System.out.println(ans);
	}
}