package gold;

import java.io.*;
import java.util.*;

public class BOJ_7569 {

    static int N, M, H;
    static int[][][] box;
    static int[][][] day;
    static int[] di = {0, 1, 0, -1, 0, 0};
    static int[] dj = {1, 0, -1, 0, 0, 0};
    static int[] dh = {0, 0, 0, 0, 1, -1};
    static Deque<Pos> q = new ArrayDeque<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        H = Integer.parseInt(st.nextToken());
        box = new int[N][M][H];
        day = new int[N][M][H];

        for (int t = 0; t < N * H; t++) {
            st = new StringTokenizer(br.readLine());
            int i = t % N;
            int h = t / N;
            for (int j = 0; j < M; j++) {
                int tomato = Integer.parseInt(st.nextToken());
                box[i][j][h] = tomato;
                if (tomato == 1) {
                    q.offer(new Pos(i, j, h));
                    day[i][j][h] = 1;
                }
            }
        }

        int answer = bfs();

        System.out.println(checkTmt() ? answer : -1);
    }

    public static class Pos {
        int i;
        int j;
        int h;

        public Pos(int i, int j, int h) {
            this.i = i;
            this.j = j;
            this.h = h;
        }
    }

    private static int bfs() {

        int max = 0;

        while (!q.isEmpty()) {
            Pos curr = q.poll();

            max = Math.max(max, day[curr.i][curr.j][curr.h]);
            for (int d = 0; d < 6; d++) {
                int ni = curr.i + di[d];
                int nj = curr.j + dj[d];
                int nh = curr.h + dh[d];
                if (canGo(ni, nj, nh)) {
                    q.offer(new Pos(ni, nj, nh));
                    day[ni][nj][nh] = day[curr.i][curr.j][curr.h] + 1;
                    box[ni][nj][nh] = 1;
                }
            }
        }

        return max - 1;
    }

    private static boolean canGo(int i, int j, int h) {
        return 0 <= i && i < N && 0 <= j && j < M && 0 <= h && h < H && box[i][j][h] == 0 ;
    }

    private static boolean checkTmt() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                for (int h = 0; h < H; h++) {
                    if (box[i][j][h] == 0) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}
