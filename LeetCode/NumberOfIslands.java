
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;

/**
 * NumberOfIslands
 */
public class NumberOfIslands {

    static class Point {

        int i;
        int j;

        public Point(int i, int j) {
            this.i = i;
            this.j = j;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }

            Point other = (Point) obj;

            return i == other.i && j == other.j;
        }

        @Override
        public int hashCode() {
            return Objects.hash(i, j);
        }
    }

    public int numIslands(char[][] grid) {
        int islands = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    islands++;
                    Set<Point> set = new HashSet<>();
                    Queue<Point> queue = new LinkedList<>();
                    queue.offer(new Point(i, j));
                    set.add(new Point(i, j));
                    while (!queue.isEmpty()) {
                        Point p = queue.poll();
                        grid[p.i][p.j]= '0'; 
                        if (p.i + 1 < grid.length && !set.contains(new Point(p.i + 1, p.j)) && grid[p.i + 1][p.j] == '1') {
                            queue.offer(new Point(p.i + 1, p.j));
                            set.add(new Point(p.i + 1, p.j));
                        }
                        if (p.j + 1 < grid[0].length && !set.contains(new Point(p.i, p.j + 1)) && grid[p.i][p.j + 1] == '1') {
                            queue.offer(new Point(p.i, p.j + 1));
                            set.add(new Point(p.i, p.j + 1));
                        }
                        if (p.i - 1 >= 0 && !set.contains(new Point(p.i - 1, p.j)) && grid[p.i - 1][p.j] == '1') {
                            queue.offer(new Point(p.i - 1, p.j));
                            set.add(new Point(p.i - 1, p.j));
                        }
                        if (p.j - 1 >= 0 && !set.contains(new Point(p.i, p.j - 1)) && grid[p.i][p.j - 1] == '1') {
                            queue.offer(new Point(p.i, p.j - 1));
                            set.add(new Point(p.i, p.j - 1));
                        }
                    }
                }
            }
        }
        return islands;
    }
}
