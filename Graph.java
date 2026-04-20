class Graph {
    Station[] stations;
    int size;

    public Graph(int n) {
        stations = new Station[n];
        size = 0;
    }

    void addStation(String name, int p) {
        stations[size++] = new Station(name, p);
    }

    Station find(String name) {
        for (int i = 0; i < size; i++) {
            if (stations[i].name.equals(name))
                return stations[i];
        }
        return null;
    }

    void addEdge(String a, String b, int w) {
        Station s1 = find(a);
        Station s2 = find(b);
        s1.addNeighbor(s2, w);
        s2.addNeighbor(s1, w);
    }

    Result dijkstra(String start, String end, boolean comfort) {
        int[] dist = new int[size];
        int[] prev = new int[size];
        boolean[] visited = new boolean[size];

        for (int i = 0; i < size; i++) {
            dist[i] = 999999;
            prev[i] = -1;
        }

        int startIdx = indexOf(start);
        dist[startIdx] = 0;

        MinHeap pq = new MinHeap(100);
        pq.add(start, 0);

        while (!pq.isEmpty()) {
            String curName = pq.poll();
            int u = indexOf(curName);

            if (visited[u]) continue;
            visited[u] = true;

            for (int i = 0; i < stations[u].size; i++) {
                Station nb = stations[u].neighbors[i];
                int v = indexOf(nb.name);

                int w = stations[u].weights[i];
                if (comfort) w += nb.passengers;

                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    prev[v] = u;
                    pq.add(nb.name, dist[v]);
                }
            }
        }

        // สร้าง path
        String[] path = new String[50];
        int len = 0;

        int cur = indexOf(end);
        while (cur != -1) {
            path[len++] = stations[cur].name;
            cur = prev[cur];
        }

        // reverse
        for (int i = 0; i < len / 2; i++) {
            String t = path[i];
            path[i] = path[len - i - 1];
            path[len - i - 1] = t;
        }

        return new Result(path, len, dist[indexOf(end)]);
    }

    int indexOf(String name) {
        for (int i = 0; i < size; i++) {
            if (stations[i].name.equals(name))
                return i;
        }
        return -1;
    }
}