
import java.io.*;
import java.util.*;


public class Main {
    static List<List<Integer>> graph;
    static boolean[] visited;
    static StringBuilder sb;

    public static void main(String[] args) throws IOException{

        //첫째 줄에 정점의 개수 N(1 ≤ N ≤ 1,000), 간선의 개수 M(1 ≤ M ≤ 10,000), 탐색을 시작할 정점의 번호 V가 주어진다.
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        sb = new StringBuilder();

        int N = Integer.parseInt(st.nextToken());
        visited = new boolean[N+1];
        int M = Integer.parseInt(st.nextToken());
        int start = Integer.parseInt(st.nextToken());

        graph = new ArrayList<>();

        for (int i = 0; i <= N; i++) { //	정점의 연결 정보를 저장할 공간 생성
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        for (int i = 1; i <= N; i++) {
            Collections.sort(graph.get(i));
        }
        

        dfs(start);
        sb.append("\n");
        Arrays.fill(visited,false);

        bfs(start);
        System.out.println(sb);


    }

    public static void dfs(int cur) {
        visited[cur] = true;
        sb.append(cur).append(" ");
        for (int next : graph.get(cur)) {
            if (!visited[next]) {
                dfs(next);
            }
        }
    }

    public static void bfs(int start) {
        Deque<Integer> q = new ArrayDeque<>();
        q.add(start);
        visited[start] = true;
        sb.append(start).append(" ");

        while (!q.isEmpty()) {
            int cur = q.poll();
            for (int next : graph.get(cur)) {
                if (!visited[next]) {
                    q.add(next);
                    visited[next] = true;
                    sb.append(next).append(" ");
                }
            }
        }





    }

}
