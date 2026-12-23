
import java.io.*;
import java.util.*;


public class Main {
    static int N;
    static int M;
    static List<List<Integer>> graph;
    static boolean[] visited;
    static int count;
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        StringBuilder sb = new StringBuilder();

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());


        graph = new ArrayList<>();
        visited = new boolean[N + 1];

        for (int i = 0; i < N + 1; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            graph.get(b).add(a);
        }


        //최댓값을 저장하는 변수와 최댓값을 가진 정점 번호를 저장하는 변수를 분리
        int max = 0;


        List<Integer> result = new ArrayList<>();

        for (int i = 1; i <= N; i++) {
            int num = bfs(i);

            if (max == num) {
                result.add(i);
            }
            else if (max < num) {
                result.clear();
                max = num;
                result.add(i);
            }

        }

        Collections.sort(result);

        for (int num : result) {
            sb.append(num).append(" ");
        }

        System.out.println(sb);

    }

    public static int bfs(int start) {
        visited = new boolean[N + 1];
        count = 0;
        Deque<Integer> q = new ArrayDeque<>();
        q.add(start);
        visited[start] = true;
        count++;

        while (!q.isEmpty()) {
            int cur = q.poll();

            for (int next : graph.get(cur)) {
                if (!visited[next]) {
                    q.add(next);
                    visited[next] = true;
                    count++;
                }

            }


        }


        return count;
    }


}
