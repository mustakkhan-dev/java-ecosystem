import java.util.ArrayList;
import java.util.List;

public class RatInAMazeBacktracking {
    static List<String> findPaths(int[][] maze) {
        int n = maze.length;
        List<String> paths = new ArrayList<>();
        if (maze[0][0] == 0 || maze[n - 1][n - 1] == 0) return paths;
        boolean[][] visited = new boolean[n][n];
        dfs(maze, 0, 0, n, visited, new StringBuilder(), paths);
        return paths;
    }

    private static void dfs(int[][] maze, int r, int c, int n, boolean[][] visited,
                            StringBuilder path, List<String> paths) {
        if (r == n - 1 && c == n - 1) {
            paths.add(path.toString());
            return;
        }
        visited[r][c] = true;
        int[] dr = {1, 0, 0, -1};
        int[] dc = {0, -1, 1, 0};
        char[] dir = {'D', 'L', 'R', 'U'};

        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i], nc = c + dc[i];
            if (nr >= 0 && nc >= 0 && nr < n && nc < n && maze[nr][nc] == 1 && !visited[nr][nc]) {
                path.append(dir[i]);
                dfs(maze, nr, nc, n, visited, path, paths);
                path.deleteCharAt(path.length() - 1);
            }
        }
        visited[r][c] = false;
    }

    public static void main(String[] args) {
        int[][] maze = {
                {1, 0, 0, 0},
                {1, 1, 0, 1},
                {1, 1, 0, 0},
                {0, 1, 1, 1}
        };
        System.out.println("Valid maze paths: " + findPaths(maze));
    }
}
