package gold;

import java.util.*;
import java.io.*;

public class BOJ_12865 {

    static int N, K;
    static int[][] obj;

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        obj = new int[N][2];
        int[] dp = new int[K+1];    // 무게를 n만큼 담았을 떄의 최대 총 가치

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            obj[i][0] = Integer.parseInt(st.nextToken());
            obj[i][1] = Integer.parseInt(st.nextToken());
        }

        for (int[] o : obj) {
            int weight = o[0];
            int value = o[1];

            for (int i = K; i >= weight; i--) {
                dp[i] = Math.max(dp[i-weight] + value, dp[i]);
            }
        }

        System.out.println(dp[K]);

    }
}
