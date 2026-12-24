
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        for (int i = N; i >= 1 ; i--) {
            int star = (i - 1) * 2 + 1;
            int space = N - i;
            //공백찍기
            for (int j = 0; j < space; j++) {
                sb.append(" ");
            }
            //별찍기
            for (int j = 0; j < star; j++) {
                sb.append("*");
            }
            sb.append("\n");
        }

        for (int i = 2; i <= N; i++) {
            int star2 = 2 * i - 1;
            int space2 = N - i;

            //공백찍기
            for (int j = 0; j < space2; j++) {
                sb.append(" ");
            }

            for (int j = 0; j < star2; j++) {
                sb.append("*");
            }

            sb.append("\n");
        }


        System.out.println(sb);
    }

}
