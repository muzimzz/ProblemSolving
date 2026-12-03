package gold;

import java.util.*;
import java.io.*;

public class BOJ_14719 {

    static int H, W;
    static int[] block;

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        H = Integer.parseInt(st.nextToken());
        W = Integer.parseInt(st.nextToken());

        block = new int[W];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < W; i++) {
            block[i] = Integer.parseInt(st.nextToken());
        }

        int answer = 0;
        for (int i = 1; i < W-1; i++) {
            int left = calLeft(i);
            int right = calRight(i);

            answer += Math.min(left, right) - block[i];
        }

        System.out.println(answer);
    }

    public static int calLeft(int c) {

        int left = 0;
        for (int i = c; i >= 0; i--) {
            left = Math.max(left, block[i]);
        }

        return left;
    }

    public static int calRight(int c) {

        int right = 0;
        for (int i = c; i < W; i++) {
            right = Math.max(right, block[i]);
        }

        return right;
    }

}
