import java.util.Arrays;

public class Main {

    static final int INF = 1000000000;

    public static void main(String[] args) {


        int[][] matr = {
                {0, 7, 9, INF, INF, 14, 15},
                {7, 0, 10, 15, INF, INF, INF},
                {9, 10, 0, 11, INF, 2, 10},
                {INF, 15, 11, 0, 6, INF, 13},
                {INF, INF, INF, 6, 0, 9, INF},
                {14, INF, 2, INF, 9, 0, INF},
                {15, INF, 10, 13, INF, INF, 0}
        };

        deikstra(matr, 0);
    }

    static void deikstra(int[][] matr, int start) {
        int n = matr.length;

        int[] dist = new int[n];
        boolean[] used = new boolean[n];
        int[] parent = new int[n]; // для восстановления пути

        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);
        dist[start] = 0;

        for (int i = 0; i < n; i++) {
            int v = -1;


            for (int j = 0; j < n; j++) {
                if (!used[j] && (v == -1 || dist[j] < dist[v])) {
                    v = j;
                }
            }

            used[v] = true;


            for (int to = 0; to < n; to++) {
                if (matr[v][to] < INF) {
                    int newDist = dist[v] + matr[v][to];
                    if (newDist < dist[to]) {
                        dist[to] = newDist;
                        parent[to] = v; // запоминаем предка
                    }
                }
            }
        }
        char vertex = 'A';
        System.out.println("Результат алгоритма");
        System.out.println("Начальная вершина: A\n");

        for (int i = 0; i < n; i++) {
            System.out.print("A -> " + (char)(vertex + i) + " = " + dist[i]);


            if (i != start) {
                System.out.print(" (путь: ");
                printPath(parent, i, vertex);
                System.out.print(")");

                System.out.print("\n   Расчет длины: ");
                calculatePathLength(matr, parent, i, vertex);
            }
            System.out.println();
        }

        System.out.println("\nИнформация о ребрах графа:");
        printAllEdges(matr, vertex);
    }

    static void printPath(int[] parent, int target, char startChar) {
        if (parent[target] == -1) {
            System.out.print("нет пути");
            return;
        }

        String path = getPathString(parent, target, startChar);
        System.out.print(path);
    }

    // Метод для получения строки пути
    static String getPathString(int[] parent, int target, char startChar) {
        StringBuilder path = new StringBuilder();
        int current = target;

        while (current != -1) {
            if (path.length() > 0) path.insert(0, " -> ");
            path.insert(0, (char)(startChar + current));
            current = parent[current];
        }

        return path.toString();
    }

    static void calculatePathLength(int[][] matr, int[] parent, int target, char startChar) {
        if (parent[target] == -1) {
            System.out.print("нет пути");
            return;
        }

        java.util.ArrayList<Integer> path = new java.util.ArrayList<>();
        int current = target;
        while (current != -1) {
            path.add(0, current);
            current = parent[current];
        }

        int totalLength = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            int from = path.get(i);
            int to = path.get(i + 1);
            int edgeLength = matr[from][to];
            totalLength += edgeLength;

            System.out.print((char)(startChar + from) + "->" +
                    (char)(startChar + to) + "(" + edgeLength + ")");
            if (i < path.size() - 2) System.out.print(" + ");
        }
        System.out.print(" = " + totalLength);
    }
    
    static void printAllEdges(int[][] matr, char startChar) {
        int n = matr.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (matr[i][j] < INF) {
                    System.out.printf("  %s-%s: %d\n",
                            (char)(startChar + i),
                            (char)(startChar + j),
                            matr[i][j]);
                }
            }
        }
    }
}