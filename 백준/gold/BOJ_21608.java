package gold;

import java.util.*;
import java.io.*;

public class BOJ_21608 {

    static int N;
    static int[][] board;
    static List<List<Integer>> likes = new ArrayList<>();
    static List<Integer> cmd = new ArrayList<>();
    static List<Pos> pos1, pos2;
    static int[] di = {0, 1, 0, -1};
    static int[] dj = {1, 0, -1, 0};

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());
        board = new int[N][N];
        for (int i = 0; i <= N*N; i++) {
            likes.add(new ArrayList<>());
        }

        for (int i = 0; i < N*N; i++) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            cmd.add(n);
            while (st.hasMoreTokens()) {
                likes.get(n).add(Integer.parseInt(st.nextToken()));
            }
        }



        for (int student : cmd) {
            pos1 = new ArrayList<>();
            int max = 0;
            int count = 0;

            // (1) 비어있는 칸 중 좋아하는 학생이 인접한 칸에 가장 많은 칸 후보
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    if (board[i][j] != 0) continue;

                    count = check1(i, j, student);
                    if (max < count) {
                        pos1.clear();
                        max = count;
                    }

                    if (max == count) {
                        pos1.add(new Pos(i, j));
                    }
                }
            }

            if (pos1.size() == 1) {
                Pos p = pos1.get(0);
                board[p.i][p.j] = student;
                continue;
            }

            // (2) 인접한 칸 중 비어있는 칸이 가장 많은 칸
            max = 0;
            count = 0;
            pos2 = new ArrayList<>();
            for (Pos p : pos1) {
                count = check2(p.i, p.j);
                if (max < count) {
                    pos2.clear();
                    max = count;
                }

                if (max == count) {
                    pos2.add(new Pos(p.i, p.j));
                }
            }

            Pos p = pos2.get(0);
            board[p.i][p.j] = student;
        }

        System.out.println(calScore());
    }


    public static class Pos {
        int i;
        int j;

        public Pos(int i, int j) {
            this.i = i;
            this.j = j;
        }
    }

    public static int check1(int ci, int cj, int student) {
        int count = 0;
        for (int d = 0; d < 4; d++) {
            int ni = ci + di[d];
            int nj = cj + dj[d];
            if (canGo(ni, nj) && likes.get(student).contains(board[ni][nj])) {
                count++;
            }
        }

        return count;
    }

    public static int check2(int ci, int cj) {
        int count = 0;
        for (int d = 0; d < 4; d++) {
            int ni = ci + di[d];
            int nj = cj + dj[d];
            if (canGo(ni, nj) && board[ni][nj] == 0) {
                count++;
            }
        }

        return count;
    }

    public static int calScore() {
        int totalScore = 0;

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                int score = check1(i, j, board[i][j]);
                if (score > 0) {
                    totalScore += Math.pow(10, score - 1);
                }
            }
        }

        return totalScore;
    }

    public static boolean canGo(int i, int j) {
        return i >= 0 && i < N && j >= 0 && j < N;
    }
}
