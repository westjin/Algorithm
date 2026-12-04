

import java.io.*;
import java.util.*;


public class Main {

    static int[][] map;
    static boolean[] visited;
    static int N;


    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        N = Integer.parseInt(br.readLine());

        map = new int[N+1][N+1];

        for (int i = 1; i < N + 1; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 1; j < N + 1; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        for (int i = 1; i < N + 1; i++) {
            visited = new boolean[N + 1] ;
            bfs(i);

            for (int j = 1; j < N + 1; j++) {
                if (visited[j]) {
                    sb.append(1).append(" ");
                } else sb.append(0).append(" ");
            }
            sb.append("\n");
        }

        System.out.println(sb);


    }


    public static void bfs(int num) {
        Deque<Integer> q = new ArrayDeque<>();
        q.add(num);


        while (!q.isEmpty()) {

            int cur = q.poll();

            for (int i = 1; i < N+1; i++) {
                if (map[cur][i] == 1 && !visited[i]) {
                    q.add(i);
                    visited[i] = true;
                }
            }



        }




    }





}
