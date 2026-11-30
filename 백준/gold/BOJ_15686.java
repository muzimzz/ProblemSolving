package gold;

import java.util.*;
import java.io.*;

public class BOJ_15686 {

    static int answer = Integer.MAX_VALUE;
    static int N, M;
    static int[][] board;
    static int[][] dist;
    static int[] di = {0, 1, 0, -1};
    static int[] dj = {1, 0, -1, 0};
    static List<Pos> chicken = new ArrayList<>();
    static List<Pos> house = new ArrayList<>();
    static List<Integer> choose = new ArrayList<>();

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        board = new int[N][N];
        dist = new int[N][N];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                board[i][j] = Integer.parseInt(st.nextToken());
                if (board[i][j] == 1) {
                    boolean add = house.add(new Pos(i, j));
                } else if (board[i][j] == 2) {
                    chicken.add(new Pos(i, j));
                }
            }
        }

        comb(0, 0);     // 조합으로 M개의 치킨집을 뽑는다

        System.out.println(answer);
    }

    public static class Pos {
        int i;
        int j;

        public Pos(int i, int j) {
            this.i = i;
            this.j = j;
        }
    }

    public static void comb(int idx, int cnt) {
        if (cnt == M) {
            calc();     // 치킨짐 M개를 뽑았으면 도시의 치킨거리를 계산한다
            return;
        }

        for (int i = idx; i < chicken.size(); i++) {    // index i를 choose에 저장, 선택된 치킨집 좌표는 chicken.get(choose[i])
            choose.add(i);
            comb(i + 1, cnt + 1);
            choose.remove(Integer.valueOf(i));
        }
    }

    public static void calc() {
        int total = 0;
        for (int index : choose) {
            Pos p = chicken.get(index);
            board[p.i][p.j] = 3;    // 뽑힌 치킨집은 3으로 표시한다
        }

        for (int i = 0; i < house.size(); i++) {
            total += bfs(i);        // 각 집에서 뽑힌 치킨집 중 하나까지의 최단거리를 total에 더한다
        }

        for (int index : choose) {
            Pos p = chicken.get(index);     // board의 상태를 원래대로 되돌린다
            board[p.i][p.j] = 2;
        }

        answer = Math.min(answer, total);   // total이 역대 최소면 정답으로 기록
    }

    public static int bfs(int index) {// index번째 house에서 뽑힌 치킨집 까지의 최단거리 계산

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                dist[i][j] = -1;            // dist[][] 초기화, 방문하지 않은 좌표는 -1
            }
        }

        Pos start = house.get(index);

        dist[start.i][start.j] = 0;         // 출발지 = 거리 0
        Queue<Pos> q = new ArrayDeque<>();
        q.offer(start);

        while (!q.isEmpty()) {
            Pos curr = q.poll();

            if (board[curr.i][curr.j] == 3) {
                return dist[curr.i][curr.j];
            }

            for (int d = 0; d < 4; d++) {
                Pos next = new Pos(curr.i + di[d], curr.j + dj[d]);
                if (canGo(next.i, next.j)) {
                    dist[next.i][next.j] = dist[curr.i][curr.j] + 1;
                    q.offer(next);
                }
            }
        }

        return -999;    // 비정상 bfs
    }

    public static boolean canGo(int i, int j) {
        return i >= 0 && i < N && j >= 0 && j < N && dist[i][j] == -1;
    }
}