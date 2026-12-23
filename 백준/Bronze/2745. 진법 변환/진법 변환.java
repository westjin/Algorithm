
import java.util.*;
import java.io.*;



public class Main {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        String target = st.nextToken();
        int jinbob = Integer.parseInt(st.nextToken());

        int result = Integer.parseInt(target, jinbob);
        System.out.println(result);



    }
}
