
import java.util.*;
import java.io.*;


public class Main {
    static int N;
    static int[][] map;
    static boolean[][] visited;

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();

        map = new int[N][N];
        visited = new boolean[N][N];

        for (int i = 0; i < N; i++) {
            String row = br.readLine();
            for (int j = 0; j < N; j++) {
                map[i][j] = row.charAt(j) - '0';
            }
        }

        int total = 0;
        ArrayList<Integer> danji = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (!visited[i][j] && map[i][j] == 1) {
                    total ++;
                    danji.add(bfs(i,j));
                }
            }
        }

        Collections.sort(danji);
        
        sb.append(total).append("\n");
        for (int num : danji) {
            sb.append(num).append("\n");
        }

        System.out.println(sb);

    }

    public static int bfs(int x, int y) {

        Deque<int[]> q = new ArrayDeque<>();
        int count = 0;
        q.add(new int[]{x, y});
        visited[x][y] = true;
        count++;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!q.isEmpty()) {

            int[] cur = q.poll();
            int cx = cur[0];
            int cy = cur[1];

            for (int i = 0; i < 4; i++) {
                int nx = cx + dx[i];
                int ny = cy + dy[i];

                if (nx >= 0 && nx < N && ny >= 0 && ny < N && !visited[nx][ny]
                    && map[nx][ny] == 1) {
                    count++;
                    visited[nx][ny] = true;
                    q.add(new int[]{nx, ny});
                }
            }
        }

        return count;

    }

}
