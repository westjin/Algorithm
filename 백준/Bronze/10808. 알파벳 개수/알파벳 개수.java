
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String target = br.readLine();
        StringBuilder sb = new StringBuilder();

        int[] arr = new int[26];

        for (int i = 0; i < target.length(); i++) {
            int index = target.charAt(i) - 'a';
            arr[index]++;
        }


        for (int num : arr) {
            sb.append(num).append(" ");
        }

        System.out.println(sb);


    }
}
