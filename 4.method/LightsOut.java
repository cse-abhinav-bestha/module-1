import java.util.Scanner;
public class LightsOut{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int input[][] = new int[3][3];
		int lights[][] = new int[3][3];

		for(int i=0;i<3;i++){
			for(int j=0;j<3;j++){
				input[i][j]=sc.nextInt();
				lights[i][j]=1;
			}
		}

		for(int i=0;i<3;i++){
			for(int j=0;j<3;j++){
				if(input[i][j]%2!=0){

					lights[i][j]=toggle(lights[i][j]);
					if((i+1)<3){
						lights[i+1][j]=toggle(lights[i+1][j]);
					}
					if((i-1)>=0){
						lights[i-1][j]=toggle(lights[i-1][j]);
					}

					if((j+1)<3){
						lights[i][j+1]=toggle(lights[i][j+1]);
					}
					if((j-1)>=0){
						lights[i][j-1]=toggle(lights[i][j-1]);
					}
				}
			}
		}

		for(int i=0;i<3;i++){
			for(int j=0;j<3;j++){
				System.out.print(lights[i][j]);
			}
			System.out.println();
		}
		sc.close();

	}

	public static int toggle(int num){
		if(num==0) return 1;
		return 0;
	}

}