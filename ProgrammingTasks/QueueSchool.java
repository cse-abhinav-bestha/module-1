import java.util.Scanner;

public class QueueSchool {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int t = sc.nextInt();
        String s = sc.next();

        for (int i = 0; i < t; i++) {
            String ans = "";

            for (int j = 0; j < n; j++) {
                if (s.charAt(j) == 'B' && j + 1 < n && s.charAt(j + 1) == 'G') {
                    ans += "GB";
                    j++; 
                } else {
                    ans += s.charAt(j);
                }
            }

            s = ans; 
        }

        System.out.println(s);
        sc.close();
    }
}
