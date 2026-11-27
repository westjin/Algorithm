
import java.io.*;
import java.util.*;


public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();
        int[] value = new int[N+1];
        for (int i = 1; i <= N; i++) {
            value[i] = Integer.parseInt(st.nextToken());
        }

        Deque<Integer> queue = new ArrayDeque<>();

        for (int i = 1; i <= N; i++) {
            queue.add(i);
        }

        int num = 0;
        int move = 0;

        while (true) {
            if (queue.isEmpty()) {
                break;
            }

            if (move > 0) {
                for (int i = 0; i < move -1; i++) {
                    queue.addLast(queue.pollFirst());
                }

            } else if (move < 0) {
                move = Math.abs(move);
                for (int i = 0; i < move; i++) {
                    queue.addFirst(queue.pollLast());
                }
            }

            num = queue.poll();
            sb.append(num).append(" ");
            move = value[num];
        }

        System.out.println(sb);

    }

}
