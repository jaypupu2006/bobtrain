class MinHeap {
    String[] nodes;
    int[] dist;
    int size;

    public MinHeap(int n) {
        nodes = new String[n];
        dist = new int[n];
        size = 0;
    }

    void add(String node, int d) {
        nodes[size] = node;
        dist[size] = d;
        heapifyUp(size);
        size++;
    }

    String poll() {
        String res = nodes[0];
        nodes[0] = nodes[size - 1];
        dist[0] = dist[size - 1];
        size--;
        heapifyDown(0);
        return res;
    }

    boolean isEmpty() {
        return size == 0;
    }

    void heapifyUp(int i) {
        while (i > 0) {
            int p = (i - 1) / 2;
            if (dist[i] < dist[p]) {
                swap(i, p);
                i = p;
            } else break;
        }
    }

    void heapifyDown(int i) {
        while (true) {
            int l = i * 2 + 1;
            int r = i * 2 + 2;
            int smallest = i;

            if (l < size && dist[l] < dist[smallest]) smallest = l;
            if (r < size && dist[r] < dist[smallest]) smallest = r;

            if (smallest != i) {
                swap(i, smallest);
                i = smallest;
            } else break;
        }
    }

    void swap(int i, int j) {
        String t1 = nodes[i];
        nodes[i] = nodes[j];
        nodes[j] = t1;

        int t2 = dist[i];
        dist[i] = dist[j];
        dist[j] = t2;
    }
}