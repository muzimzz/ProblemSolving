package gold;

import java.util.*;
import java.io.*;

public class BOJ_1753 {

    static int N, M;
    static List<List<Edge>> graph = new ArrayList<>();
    static int[] dist;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        dist = new int[N + 1];

        int start = Integer.parseInt(br.readLine());
        for (int i = 0; i <= N; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());

            graph.get(u).add(new Edge(v, w));
        }

        for (int i = 0; i <= N; i++) {
            dist[i] = Integer.MAX_VALUE;
        }

        dist[start] = 0;
        bfs(start);

        for (int i = 1; i <= N; i++) {
            sb.append(dist[i] == Integer.MAX_VALUE ? "INF" : dist[i]).append("\n");
        }

        System.out.println(sb);

    }

    public static class Edge {
        int to;
        int weight;

        public Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }


    public static void bfs(int start) {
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


    }
}
