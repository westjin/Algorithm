
import java.io.*;
import java.util.*;


public class Main {

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(st.nextToken());
        int count = Integer.parseInt(st.nextToken());

        Deque<Integer> queue = new ArrayDeque<>();

        for (int i = 1; i <= N; i++) {
            queue.add(i);
        }

        sb.append("<");
        while (true) {
            if (queue.size() == 1) {
                sb.append(queue.poll());
                break;
            }

            for (int i = 1; i <count ; i++) {
                queue.addLast(queue.poll());
            }
            sb.append(queue.poll()).append(", ");
        }
        sb.append(">");

        System.out.println(sb);

    }

}
