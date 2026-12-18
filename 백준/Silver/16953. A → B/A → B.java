
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int start = Integer.parseInt(st.nextToken());
        int target = Integer.parseInt(st.nextToken());

        long num = bfs(start, target);
        System.out.println(num);

    }

    public static long bfs(int start, int target) {

        Deque<long[]> q = new ArrayDeque<>();
        long[] arr = {start, 1};

        q.add(arr);

        while (!q.isEmpty()) {
            long[] cur = q.poll();

            long num1 = cur[0] * 2;
            long num2 = cur[0] * 10 + 1;
            long count = cur[1] + 1;


            if (num1 == target) {
                return count;
            } else if (num2 == target) {
                return count;
            }

            if (num1 <= target) {
                q.add(new long[]{num1, count});
            }

            if (num2 <= target) {
                q.add(new long[]{num2, count});
            }

        }

        return -1;

    }
}
