import java.util.Scanner;
import java.util.HashSet;

public class BeautifulYear{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		 int year = sc.nextInt();
		

		for(int i=year+1; ;i++){
			HashSet<Integer> st = new HashSet<>();
			int temp=i;
			while(temp!=0){
				st.add(temp%10);
				temp/=10;
			}
			if(st.size()==4){
				System.out.println(i);
				break;
			}
		}

		sc.close();



	}
}