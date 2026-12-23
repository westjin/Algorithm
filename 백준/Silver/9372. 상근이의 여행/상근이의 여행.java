
import java.io.*;
import java.util.*;

public class Main {

    static List<List<Integer>> graph;
    static boolean[] visited;
    static int N;
    static int M;
    static int count;


    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int total = Integer.parseInt(br.readLine());
        StringTokenizer st;



        for (int i = 0; i < total; i++) {
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());

            graph = new ArrayList<>();
            for (int j = 0; j <= N; j++) {
                graph.add(new ArrayList<>());
            }

            for (int j = 0; j < M; j++) {
                st = new StringTokenizer(br.readLine());
                int a = Integer.parseInt(st.nextToken());
                int b = Integer.parseInt(st.nextToken());

                graph.get(a).add(b);
                graph.get(b).add(a);

            }
            bfs();

            sb.append(count).append("\n");
        }


        System.out.println(sb);
    }

    public static void bfs(){
        Deque<Integer> q = new ArrayDeque<>();
        visited = new boolean[N+1];
        q.add(1);
        visited[1] = true;
        count = 0;


        while (!q.isEmpty()) {
            int cur = q.poll();
            for (int num : graph.get(cur)) {
                if (!visited[num]) {
                    q.add(num);
                    visited[num] = true;
                    count++;
                }
            }
        }



    }


}
