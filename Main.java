class Main {

    static String addTime(String t, int m) {
        int h = (t.charAt(0)-'0')*10 + (t.charAt(1)-'0');
        int min = (t.charAt(3)-'0')*10 + (t.charAt(4)-'0');

        min += m;
        h += min / 60;
        min %= 60;

        return String.format("%02d:%02d", h, min);
    }

    static void printTable(Result r, String startTime, int stay) {
        System.out.println("\n=====================================");
        System.out.println("          TRAIN SCHEDULE");
        System.out.println("=====================================");
        System.out.println("| Station        | Time       |");
        System.out.println("-------------------------------------");

        String time = startTime;

        for (int i = 0; i < r.length; i++) {
            System.out.printf("| %-13s | %-10s |\n", r.path[i], time);
            time = addTime(time, stay);
        }

        System.out.println("=====================================\n");
    }

    public static void main(String[] args) {

        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Stations: ");
        int n = sc.nextInt();

        Graph g = new Graph(n);

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int p = sc.nextInt();
            g.addStation(name, p);
        }

        System.out.print("Edges: ");
        int e = sc.nextInt();

        for (int i = 0; i < e; i++) {
            String a = sc.next();
            String b = sc.next();
            int w = sc.nextInt();
            g.addEdge(a, b, w);
        }

        String start = sc.next();
        String end = sc.next();

        String time = sc.next();
        int stay = sc.nextInt();

        Result fast = g.dijkstra(start, end, false);
        Result comfy = g.dijkstra(start, end, true);

        System.out.println("\n========== RESULT ==========");
        System.out.println("\n========== RESULT ==========");

// 🔴 FASTEST
System.out.println("\n🚀 FASTEST PATH");
System.out.print("Path: ");
for (int i = 0; i < fast.length; i++) {
    System.out.print(fast.path[i] + " ");
}
System.out.println("\nTotal Time: " + fast.cost);
printDetailedPath(g, fast, false);

// 🔵 COMFORT
System.out.println("\n😌 COMFORT PATH");
System.out.print("Path: ");
for (int i = 0; i < comfy.length; i++) {
    System.out.print(comfy.path[i] + " ");
}
System.out.println("\nTotal Cost: " + comfy.cost);
printDetailedPath(g, comfy, true);

// ตารางเวลา
printTable(fast, time, stay);

        printTable(fast, time, stay);
    }

    static void printDetailedPath(Graph g, Result r, boolean comfort) {
    System.out.println("-------------------------------------");
    System.out.println("Route Detail:");
    
    int total = 0;

    for (int i = 0; i < r.length - 1; i++) {
        Station s1 = g.find(r.path[i]);
        Station s2 = g.find(r.path[i + 1]);

        int time = 0;

        // หา weight ของ edge
        for (int j = 0; j < s1.size; j++) {
            if (s1.neighbors[j] == s2) {
                time = s1.weights[j];
                break;
            }
        }

        int cost = time;

        // ถ้าเป็น comfort เพิ่มคน
        if (comfort) {
            cost += s2.passengers;
        }

        total += cost;

        System.out.println(
            s1.name + " → " + s2.name +
            " | time: " + time +
            (comfort ? " + crowd(" + s2.passengers + ")" : "") +
            " = " + cost
        );
    }

    System.out.println("TOTAL = " + total);
    System.out.println("-------------------------------------");
}
}