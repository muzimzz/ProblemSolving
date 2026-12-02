package gold;

import java.util.*;
import java.io.*;

public class BOJ_14503 {

    static int N, M;
    static int[][] board;
    static int[] di = new int[] {-1, 0, 1, 0};
    static int[] dj = new int[] {0, 1, 0, -1};

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        board = new int[N][M];

        st = new StringTokenizer(br.readLine());
        int ci = Integer.parseInt(st.nextToken());
        int cj = Integer.parseInt(st.nextToken());
        int dir = Integer.parseInt(st.nextToken());

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int answer = 0;

        while (true) {

            if (board[ci][cj] == 0) {
                answer++;
            }
            board[ci][cj] = 2;

            // 주변 4칸 중 청소되지 않은 빈 칸이 없는 경우
            if (!check(ci, cj)) {
                // 뒤가 벽이라 후진할 수 없으면 작동 종료
                if (isWall(ci - di[dir], cj - dj[dir])) {
                    break;
                } else {    // 있다면 방향은 유지하고 한 칸 후진
                    ci = ci - di[dir];
                    cj = cj - dj[dir];
                }
            } else {    // 청소되지 않은 빈 칸이 있는 경우
                dir = (dir + 3) % 4;
                if (canGo(ci + di[dir], cj + dj[dir])) {
                    ci = ci + di[dir];
                    cj = cj + dj[dir];
                }
            }
        }

        System.out.println(answer);
    }

    // 주변 네 칸 중 청소할 수 있는 칸이 있는가
    public static boolean check(int ci, int cj) {
        for (int d = 0; d < 4; d++) {
            int ni = ci + di[d];
            int nj = cj + dj[d];
            if (canGo(ni, nj)) {
                return true;
            }
        }

        return false;
    }

    public static boolean canGo(int i, int j) {
        return i >= 0 && i < N && j >= 0 && j < M && board[i][j] == 0;
    }

    public static boolean isWall(int i, int j) {
        return i >= 0 && i < N && j >= 0 && j < M && board[i][j] == 1;
    }

}
