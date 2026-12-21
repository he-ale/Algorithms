
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class TenKindsOfPeople {

    static class Point {

        int i;
        int j;

        public Point(int i, int j) {
            this.i = i;
            this.j = j;
        }
    }

    static int[][] components;
    static int componentId = 0;

    static int[] di = {1, -1, 0, 0};
    static int[] dj = {0, 0, 1, -1};

    public static void bfs(int r, int c, char[][] map,
            int startI, int startJ) {

        char type = map[startI][startJ];

        Queue<Point> queue = new ArrayDeque<>();
        queue.offer(new Point(startI, startJ));

        components[startI][startJ] = componentId;

        while (!queue.isEmpty()) {
            Point p = queue.poll();

            for (int k = 0; k < 4; k++) {
                int ni = p.i + di[k];
                int nj = p.j + dj[k];

                if (ni >= 0 && ni < r
                        && nj >= 0 && nj < c
                        && components[ni][nj] == 0
                        && map[ni][nj] == type) {

                    components[ni][nj] = componentId;
                    queue.offer(new Point(ni, nj));
                }
            }
        }
    }

    public static String solve(char[][] map, int r1, int c1,
            int r2, int c2) {

        int id1 = components[r1 - 1][c1 - 1];
        int id2 = components[r2 - 1][c2 - 1];

        if (id1 != id2) {
            return "neither";
        }

        return map[r1 - 1][c1 - 1] == '0'
                ? "binary"
                : "decimal";
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            int r = sc.nextInt();
            int c = sc.nextInt();

            char[][] map = new char[r][c];
            components = new int[r][c];

            for (int i = 0; i < r; i++) {
                map[i] = sc.next().toCharArray();
            }

            // Preprocesamiento: calcular todos los componentes.
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {

                    if (components[i][j] == 0) {
                        componentId++;
                        bfs(r, c, map, i, j);
                    }
                }
            }

            int q = sc.nextInt();

            StringBuilder output = new StringBuilder();

            for (int i = 0; i < q; i++) {
                int r1 = sc.nextInt();
                int c1 = sc.nextInt();
                int r2 = sc.nextInt();
                int c2 = sc.nextInt();

                output.append(solve(map, r1, c1, r2, c2))
                        .append('\n');
            }

            System.out.print(output);
        }
    }
}
