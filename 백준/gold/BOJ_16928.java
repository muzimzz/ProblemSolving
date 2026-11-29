package gold;

import java.util.*;
import java.io.*;

public class BOJ_16928 {

    static int N, M;
    static int[] dp = new int[101];
    static int[] ladder = new int[101];

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        for (int i = 0; i < N+M; i++) {
            st = new StringTokenizer(br.readLine());
            int from = Integer.parseInt(st.nextToken());
            int to = Integer.parseInt(st.nextToken());

            ladder[from] = to;
        }

        for (int i = 0; i <= 100; i++) {
            dp[i] = Integer.MAX_VALUE;
        }

        dp[1] = 0;
        bfs(1);

        System.out.println(dp[100]);

    }

    public static void bfs(int start) {

        Deque<Integer> q = new ArrayDeque<>();
        q.offer(start);

        while (!q.isEmpty()) {
            int curr = q.poll();
            if (ladder[curr] != 0) {
                int next = ladder[curr];
                if (dp[next] > dp[curr]) {
                    dp[next] = dp[curr];
                    q.offer(next);
                }
                continue;
            }

            for (int i = 1; i <= 6; i++) {
                int next = curr + i;
                if (next > 100) continue;

                next = curr + i;
                if (dp[next] > dp[curr] + 1) {
                    dp[next] = dp[curr] + 1;
                    q.offer(next);
                }
            }
        }

    }
}
