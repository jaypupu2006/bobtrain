class Station {
    String name;
    int passengers;

    Station[] neighbors;
    int[] weights;
    int size;

    public Station(String name, int passengers) {
        this.name = name;
        this.passengers = passengers;
        neighbors = new Station[20];
        weights = new int[20];
        size = 0;
    }

    public void addNeighbor(Station s, int w) {
        neighbors[size] = s;
        weights[size] = w;
        size++;
    }
}