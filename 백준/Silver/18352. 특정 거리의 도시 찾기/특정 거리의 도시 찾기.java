
import java.io.*;
import java.util.*;

public class Main {
    static int N;
    static int M;
    static int K;
    static int X;
    static int[] dist;
    static boolean[] visited;
    static List<List<Integer>> graph;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        //도시의 개수 N, 도로의 개수 M, 거리 정보 K, 출발 도시의 번호 X

        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        X = Integer.parseInt(st.nextToken());

        dist = new int[N + 1];
        visited =  new boolean[N + 1];


        graph = new ArrayList<>();

        for (int i = 0; i <= N; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            graph.get(a).add(b);
        }

        bfs();
        boolean status = false;

        for (int i = 1; i <= N; i++) {
            if (dist[i] == K) {
                status = true;
                sb.append(i).append("\n");
            }
        }
        if (status) {
            System.out.println(sb);
        }
        else System.out.println(-1);

    }

    public static void bfs() {

        Deque<Integer> q = new ArrayDeque<>();
        q.add(X);
        visited[X] = true;
        dist[X] = 0;

        while (!q.isEmpty()) {
            int cur = q.poll();

            for (int next : graph.get(cur)) {
                if (!visited[next]) {
                    q.add(next);
                    visited[next] = true;
                    dist[next] = dist[cur] + 1;
                }
            }
        }
    }


}
