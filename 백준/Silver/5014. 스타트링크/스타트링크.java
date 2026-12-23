
import java.io.*;
import java.util.*;

public class Main {

    static int F;
    static int S;
    static int G;
    static int U;
    static int D;
    static int[] arr;
    static boolean[] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        F = Integer.parseInt(st.nextToken()); //총 층수
        S = Integer.parseInt(st.nextToken()); // 내 위치
        G = Integer.parseInt(st.nextToken()); //목표 층
        U = Integer.parseInt(st.nextToken()); //U층을 가는 버튼
        D = Integer.parseInt(st.nextToken()); //D층을 가는 버튼
        arr = new int[F+1];
        visited = new boolean[F+1];

        int count = bfs();
        if (count == -1) {
            System.out.println("use the stairs");
        }else System.out.println(count);


    }

    public static int bfs(){
        Deque<Integer> q = new ArrayDeque<>();
        q.add(S);
        visited[S] = true;
        int count = 0;

        arr[S] = 0;

        int du = U;
        int dd = D;

        while (!q.isEmpty()) {
            int cur = q.poll();
            if (cur == G) {
                return arr[G];
            }

            int un = cur + du;
            int dn = cur - dd;

            if (un > 0 && un <= F && !visited[un]) {
                q.add(un);
                visited[un] = true;
                arr[un] = arr[cur] + 1;
            }

            if (dn > 0 && dn <= F && !visited[dn]) {
                q.add(dn);
                visited[dn] = true;
                arr[dn] = arr[cur] + 1;
            }

        }

        return -1;
    }
}
