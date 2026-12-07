package gold;

import java.util.*;
import java.io.*;

public class BOJ_1261 {

    static int N, M;
    static int[][] board;
    static int[][] dist;
    static int[] di = {0, 1, 0, -1};
    static int[] dj = {1, 0, -1, 0};

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());

        board = new int[N][M];
        dist = new int[N][M];
        for (int i = 0; i < N; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }

        for (int i = 0; i < N; i++) {
            String row = br.readLine();
            for (int j = 0; j < M; j++) {
                board[i][j] = row.charAt(j) - '0';
            }
        }

        bfs(0, 0);

        System.out.println(dist[N-1][M-1]);

    }

    public static void bfs(int si, int sj) {

        Deque<int[]> q = new ArrayDeque<>();
        dist[si][sj] = 0;
        q.offer(new int[] {0, 0, 0});   // 좌표와 누적거리

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int ci = curr[0];
            int cj = curr[1];
            int ds = curr[2];   // dist sum

            if (ds > dist[ci][cj]) continue;

            for (int d = 0; d < 4; d++) {
                int ni = ci + di[d];
                int nj = cj + dj[d];
                if (canGo(ni, nj)) {
                    if (dist[ni][nj] > board[ni][nj] + ds) {
                        dist[ni][nj] = board[ni][nj] + ds;
                        if (board[ni][nj] == 0) {
                            q.offerFirst(new int[] {ni, nj, dist[ni][nj]});
                        } else {
                            q.offerLast(new int[] {ni, nj, dist[ni][nj]});
                        }

                    }
                }
            }
        }
    }

    private static boolean canGo(int ni, int nj) {
        return 0 <= ni && ni < N && 0 <= nj && nj < M;
    }
}
