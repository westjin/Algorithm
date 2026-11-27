import java.util.*;
import java.io.*;


public class Main {

    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        Deque<Integer> deque = new ArrayDeque<>();


        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            int cmd = Integer.parseInt(st.nextToken());

            if (cmd == 1) {
                deque.addFirst(Integer.parseInt(st.nextToken()));
            } else if (cmd == 2) {
                deque.addLast(Integer.parseInt(st.nextToken()));
            } else if (cmd == 3) {
                if (deque.isEmpty()) {
                    sb.append(-1).append("\n");
                } else {
                    sb.append(deque.poll()).append("\n");
                }
            } else if (cmd == 4) {
                if (deque.isEmpty()) {
                    sb.append(-1).append("\n");
                } else {
                    sb.append(deque.pollLast()).append("\n");
                }
            } else if (cmd == 5) {
                sb.append(deque.size()).append("\n");
            } else if (cmd == 6) {
                if (deque.isEmpty()) {
                    sb.append(1).append("\n");
                } else {
                    sb.append(0).append("\n");
                }
            } else if (cmd == 7) {
                if (deque.isEmpty()) {
                    sb.append(-1).append("\n");
                } else {
                    sb.append(deque.peek()).append("\n");
                }
            } else {
                if (deque.isEmpty()) {
                    sb.append(-1).append("\n");
                }else {
                    sb.append(deque.peekLast()).append("\n");
                }
            }

        }

        System.out.println(sb);
    }

}
