
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        String str = br.readLine();


        for (int i = 0; i < str.length(); i+=10) {
            sb.append(str.substring(i, Math.min(i + 10, str.length()))).append("\n");
        }


        System.out.println(sb);


    }
}
