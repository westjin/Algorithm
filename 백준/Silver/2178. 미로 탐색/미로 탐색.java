import java.io.*;
import java.util.*;



public class Main {

    static boolean[][] visited;
    static int[][] map;
    static int N;
    static int M;



    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        map = new int[N + 1][M + 1];
        visited = new boolean[N + 1][M + 1];

        for (int i = 1; i <= N; i++) {
            String row = br.readLine();
            for (int j = 1; j <= M; j++) {
                map[i][j] = row.charAt(j - 1) - '0';
            }
        }

        map[1][1] = 1;
        bfs(1, 1);

        System.out.println(map[N][M]);

    }

    public static void bfs(int x, int y) {
        Deque<int[]> q = new ArrayDeque<>();
        q.add(new int[]{x, y});
        visited[x][y] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            int cx = cur[0];
            int cy = cur[1];

            int[] dx = {-1, 1, 0, 0};
            int[] dy = {0, 0, -1, 1};

            for (int i = 0; i < 4; i++) {
                int nx = cx + dx[i];
                int ny = cy + dy[i];

                if (nx > 0 && nx <= N && ny > 0 && ny <= M && !visited[nx][ny] && map[nx][ny] == 1) {
                    q.add(new int[]{nx, ny});
                    map[nx][ny] = map[cx][cy] + 1;
                    visited[nx][ny] = true;
                }

            }



        }



    }

}
