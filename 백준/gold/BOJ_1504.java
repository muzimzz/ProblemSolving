package gold;

import java.util.*;
import java.io.*;

public class BOJ_1504 {

    static final int INF = Integer.MAX_VALUE;
    static int N, M, A, B;
    static List<List<Edge>> graph = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        for (int i = 0; i <= N; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());

            graph.get(u).add(new Edge(v, w));
            graph.get(v).add(new Edge(u, w));
        }

        st = new StringTokenizer(br.readLine());
        A = Integer.parseInt(st.nextToken());
        B = Integer.parseInt(st.nextToken());

        int[] from1 = bfs(1);
        int[] fromA = bfs(A);
        int[] fromB = bfs(B);

        int path1 = from1[A] + fromA[B] + fromB[N];  // 1 -> A -> B -> N
        int path2 = from1[B] + fromB[A] + fromA[N];  // 1 -> B -> A -> N

        int ans = Math.min(path1, path2);
        System.out.println(ans >= INF ? -1 : ans);
    }

    public static class Edge {
        int to;
        int weight;

        public Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }


    // start에서 모든 정점까지의 최단거리 배열을 반환
    public static int[] bfs(int start) {
        int[] dist = new int[N + 1];
        Arrays.fill(dist, INF);
        dist[start] = 0;

        Queue<int[]> q = new PriorityQueue<>((o1, o2) -> {
            return o1[1] - o2[1];
        });

        q.offer(new int[] {start, 0});  // 현재 노드, 현재 노드까지의 누적 거리

        while (!q.isEmpty()) {
            int[] currNode = q.poll();
            int curr = currNode[0];
            int weight = currNode[1];

            if (weight > dist[curr]) continue;

            for (Edge e : graph.get(curr)) {
                int next = e.to;
                int newWeight = weight + e.weight;
                if (dist[next] > newWeight) {
                    dist[next] = newWeight;
                    q.offer(new int[] {next, newWeight});
                }
            }
        }

        return dist;
    }
}
