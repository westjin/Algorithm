
import java.util.*;
import java.io.*;

public class Main {
    static int N;
    static boolean[] visited;
    static List<List<Integer>> graph;
    static int[] dist;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        visited = new boolean[N+1];
        dist = new int[N + 1];
        graph = new ArrayList<>();

        for (int i = 0; i <= N; i++) {
            graph.add(new ArrayList<>());
        }

        StringTokenizer st = new StringTokenizer(br.readLine());
        int start = Integer.parseInt(st.nextToken());
        int end = Integer.parseInt(st.nextToken());

        int num = Integer.parseInt(br.readLine());

        for (int i = 0; i < num; i++) {
            st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            graph.get(a).add(b);
            graph.get(b).add(a);
        }


        int result = bfs(start, end);
        System.out.println(result);

    }

    public static int bfs(int start, int end) {
        Deque<Integer> q = new ArrayDeque<>();
        q.add(start);
        visited[start] = true;
        dist[start] = 0;

        while (!q.isEmpty()) {
            int cur = q.poll();
            if (cur == end) {
                return dist[cur];
            }


            for (int next : graph.get(cur)) {


                if (!visited[next]) {
                    q.add(next);
                    visited[next] = true;
                    dist[next] = dist[cur] + 1;
                }


            }

        }
        
        return -1;




    }

}
